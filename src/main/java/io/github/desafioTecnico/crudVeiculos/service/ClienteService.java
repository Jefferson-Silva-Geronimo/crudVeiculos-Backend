package io.github.desafioTecnico.crudVeiculos.service;

import io.github.desafioTecnico.crudVeiculos.dto.ClienteRequestDTO;
import io.github.desafioTecnico.crudVeiculos.dto.ClienteResponseDTO;
import io.github.desafioTecnico.crudVeiculos.exceptions.ResourceNotFoundException;
import io.github.desafioTecnico.crudVeiculos.model.Cliente;
import io.github.desafioTecnico.crudVeiculos.model.Usuario;
import io.github.desafioTecnico.crudVeiculos.repository.ClienteRepository;
import io.github.desafioTecnico.crudVeiculos.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;

    public ClienteResponseDTO update(Long id, ClienteRequestDTO dto){
        Cliente cliente = clienteRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado."));
        cliente.setNome(dto.nome());
        cliente.setSobrenome(dto.sobrenome());
        cliente.setCpf(dto.cpf());
        cliente.setTelefone(dto.telefone());

        Usuario usuario = usuarioRepository.findById(dto.usuario_id()).orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado."));
        cliente.setUsuario(usuario);

        cliente.setUsuario(cliente.getUsuario());

        clienteRepository.save(cliente);
        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getSobrenome(),
                cliente.getCpf(),
                cliente.getTelefone(),
                cliente.getUsuario().getId()
        );
    }

    public ClienteResponseDTO getById(Long id){
        Cliente cliente = clienteRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado."));
        return new ClienteResponseDTO(cliente.getId(), cliente.getNome(), cliente.getSobrenome(), cliente.getCpf(), cliente.getTelefone(), cliente.getUsuario().getId());
    }

    public List<ClienteResponseDTO> getAll(){
        return clienteRepository.findAll().stream()
                .map(cliente -> new ClienteResponseDTO(
                        cliente.getId(),
                        cliente.getNome(),
                        cliente.getSobrenome(),
                        cliente.getCpf(),
                        cliente.getTelefone(),
                        cliente.getUsuario().getId()
                ))
                .toList();
    }

    public void delete(Long id){
        if(!(clienteRepository.existsById(id))){
            throw new ResourceNotFoundException("Cliente não encontrado.");
        }
        clienteRepository.deleteById(id);
    }

    public void mudaStatusUsuario(Long id ,boolean status){
        Cliente cliente = clienteRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado"));
        Usuario usuario = usuarioRepository.findById(cliente.getUsuario().getId()).orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado."));
        usuario.setAtivo(status);
        usuarioRepository.save(usuario);
    }
}
