package io.github.desafioTecnico.crudVeiculos.service;

import io.github.desafioTecnico.crudVeiculos.dto.VeiculoRequestDTO;
import io.github.desafioTecnico.crudVeiculos.dto.VeiculoResponseDTO;
import io.github.desafioTecnico.crudVeiculos.exceptions.ResourceNotFoundException;
import io.github.desafioTecnico.crudVeiculos.model.Veiculo;
import io.github.desafioTecnico.crudVeiculos.repository.VeiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeiculoService {
    @Autowired
    private VeiculoRepository repository;

    public VeiculoResponseDTO save(VeiculoRequestDTO dto){
        Veiculo veiculo = new Veiculo();
        veiculo.setMarca(dto.marca());
        veiculo.setModelo(dto.modelo());
        veiculo.setAno(dto.ano());
        veiculo.setPlaca(dto.placa());
        veiculo.setPreco(dto.preco());

        repository.save(veiculo);

        return new VeiculoResponseDTO(veiculo.getId(), veiculo.getMarca(), veiculo.getModelo(), veiculo.getAno(), veiculo.getPlaca(), veiculo.getPreco());
    }

    public VeiculoResponseDTO update(Long id, VeiculoRequestDTO dto){
        Veiculo veiculo = repository.findById(id).orElseThrow(() ->  new ResourceNotFoundException("Veiculo com o ID " + id + " não encontrado."));
        veiculo.setMarca(dto.marca());
        veiculo.setModelo(dto.modelo());
        veiculo.setAno(dto.ano());
        veiculo.setPlaca(dto.placa());
        veiculo.setPreco(dto.preco());

        repository.save(veiculo);

        return new VeiculoResponseDTO(veiculo.getId(), veiculo.getMarca(), veiculo.getModelo(), veiculo.getAno(), veiculo.getPlaca(), veiculo.getPreco());
    }

    public VeiculoResponseDTO getById(Long id){
        Veiculo veiculo = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Veiculo com o ID " + id + " não encontrado."));
        return new VeiculoResponseDTO(veiculo.getId(), veiculo.getMarca(), veiculo.getModelo(), veiculo.getAno(), veiculo.getPlaca(), veiculo.getPreco());
    }

    public List<VeiculoResponseDTO> getAll(){
        return repository.findAll().stream()
                .map(v -> new VeiculoResponseDTO(
                        v.getId(),
                        v.getMarca(),
                        v.getModelo(),
                        v.getAno(),
                        v.getPlaca(),
                        v.getPreco()
                ))
                .toList();
    }

    public void deleteById(Long id){
        if(!(repository.existsById(id))){
            throw new ResourceNotFoundException("Veiculo com o ID " + id + " não encontrado.");
        }
        repository.deleteById(id);
    }
}
