package io.github.desafioTecnico.crudVeiculos.service;

import io.github.desafioTecnico.crudVeiculos.dto.VendaRequestDTO;
import io.github.desafioTecnico.crudVeiculos.dto.VendaResponseDTO;
import io.github.desafioTecnico.crudVeiculos.enums.StatusVenda;
import io.github.desafioTecnico.crudVeiculos.exceptions.ResourceNotFoundException;
import io.github.desafioTecnico.crudVeiculos.model.Cliente;
import io.github.desafioTecnico.crudVeiculos.model.Veiculo;
import io.github.desafioTecnico.crudVeiculos.model.Venda;
import io.github.desafioTecnico.crudVeiculos.repository.ClienteRepository;
import io.github.desafioTecnico.crudVeiculos.repository.VeiculoRepository;
import io.github.desafioTecnico.crudVeiculos.repository.VendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VendasService {
    @Autowired
    private VendaRepository vendaRepository;
    @Autowired
    private ClienteRepository clienteRepository;
    @Autowired
    private VeiculoRepository veiculoRepository;

    public VendaResponseDTO registrarVenda(VendaRequestDTO dto){
        Cliente cliente = clienteRepository.findById(dto.cliente_id()).orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado."));
        Veiculo veiculo = veiculoRepository.findById(dto.veiculo_id()).orElseThrow(() -> new ResourceNotFoundException("Veiculo não encontrado."));

        if(!(veiculo.getStatusVenda().name().equals("DISPONIVEL"))){
            throw new RuntimeException("Veículo já vendido ou indisponível.");
        }

        veiculo.setStatusVenda(StatusVenda.VENDIDO);
        veiculoRepository.save(veiculo);

        Venda venda = new Venda(cliente, veiculo, veiculo.getPreco(), LocalDateTime.now());
        vendaRepository.save(venda);

        return new VendaResponseDTO(
                venda.getId(),
                venda.getCliente().getId(),
                venda.getCliente().getNome(),
                venda.getVeiculo().getId(),
                venda.getVeiculo().getMarca(),
                venda.getVeiculo().getModelo(),
                venda.getPrecoFinal(),
                venda.getDataVenda()
                );
    }

    public List<VendaResponseDTO> listarVendas(){
        return vendaRepository.findAll().stream()
                .map(v -> new VendaResponseDTO(
                        v.getId(),
                        v.getCliente().getId(),
                        v.getCliente().getNome(),
                        v.getVeiculo().getId(),
                        v.getVeiculo().getMarca(),
                        v.getVeiculo().getModelo(),
                        v.getPrecoFinal(),
                        v.getDataVenda()
                ))
                .toList();
    }

    public VendaResponseDTO getVendaById(Long id){
        Venda venda = vendaRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Venda não encontrada."));
        return new VendaResponseDTO(
                venda.getId(),
                venda.getCliente().getId(),
                venda.getCliente().getNome(),
                venda.getVeiculo().getId(),
                venda.getVeiculo().getMarca(),
                venda.getVeiculo().getModelo(),
                venda.getPrecoFinal(),
                venda.getDataVenda()
        );
    }
}
