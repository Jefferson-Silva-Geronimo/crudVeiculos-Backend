package io.github.desafioTecnico.crudVeiculos.service;

import io.github.desafioTecnico.crudVeiculos.dto.LoginRequest;
import io.github.desafioTecnico.crudVeiculos.dto.LoginResponseDTO;
import io.github.desafioTecnico.crudVeiculos.dto.RegisterDTO;
import io.github.desafioTecnico.crudVeiculos.dto.UsuarioResponseDTO;
import io.github.desafioTecnico.crudVeiculos.enums.Role;
import io.github.desafioTecnico.crudVeiculos.exceptions.ResourceNotFoundException;
import io.github.desafioTecnico.crudVeiculos.model.Cliente;
import io.github.desafioTecnico.crudVeiculos.model.Usuario;
import io.github.desafioTecnico.crudVeiculos.repository.ClienteRepository;
import io.github.desafioTecnico.crudVeiculos.repository.UsuarioRepository;
import io.github.desafioTecnico.crudVeiculos.security.JWTService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuthenticationService {

    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;
    private final JWTService jwtService;
    private final ClienteRepository clienteRepository;

    public AuthenticationService(
            UsuarioRepository repository,
            PasswordEncoder encoder,
            JWTService jwtService,
            ClienteRepository clienteRepository
    ){
        this.repository = repository;
        this.encoder = encoder;
        this.jwtService = jwtService;
        this.clienteRepository = clienteRepository;
    }
    @Transactional
    public String register(RegisterDTO request){
        if(repository.existsByEmail(request.email())){
            throw new RuntimeException("Email já cadastrado.");
        }

        Usuario usuario = new Usuario();
        usuario.setEmail(request.email());
        usuario.setSenha(encoder.encode(request.senha()));
        usuario.setRole(Role.ROLE_CLIENTE);
        usuario.setAtivo(true);
        repository.save(usuario);

        Cliente cliente = new Cliente();
        cliente.setNome(request.nome());
        cliente.setSobrenome(request.sobrenome());
        cliente.setCpf(request.cpf());
        cliente.setTelefone(request.telefone());
        cliente.setUsuario(usuario);

        clienteRepository.save(cliente);

        return jwtService.generateToken(usuario);
    }

    public LoginResponseDTO login(LoginRequest request){
        Usuario usuario = repository.findByEmail(request.email()).orElseThrow(() -> new RuntimeException("Credenciais Inválidas"));
        if(!encoder.matches(request.senha(), usuario.getSenha())){
            throw new RuntimeException("Credenciais Inválidas");
        }
        String token = jwtService.generateToken(usuario);
        if(usuario.getRole().name().equals("ROLE_ADMIN")){
            return new LoginResponseDTO(token, usuario.getRole().name(), usuario.getId(), usuario.getEmail());
        }else{
            Cliente cliente = clienteRepository.findByUsuarioId(usuario.getId()).orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado no login."));
            return new LoginResponseDTO(token, usuario.getRole().name(), cliente.getId(), usuario.getEmail());
        }
    }

    public void delete(Long id){
        Usuario usuario = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Usuario não encontrado."));
        if(usuario.isAtivo() || usuario.getRole().name().equals("ROLE_ADMIN")){
            throw new RuntimeException("Não é permitido deletar usuários ativos ou administradores.");
        }

        repository.deleteById(id);
    }

    public List<UsuarioResponseDTO> listarUsers(){
        return repository.findAll().stream()
                .map(user -> new UsuarioResponseDTO(user.getId(), user.getEmail(), user.getSenha(), user.getRole().name(), user.isAtivo()))
                .toList();
    }
    public UsuarioResponseDTO getUser(Long id){
        Usuario usuario = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado."));
        return new UsuarioResponseDTO(usuario.getId(), usuario.getEmail(), usuario.getSenha(), usuario.getRole().name(), usuario.isAtivo());
    }
}
