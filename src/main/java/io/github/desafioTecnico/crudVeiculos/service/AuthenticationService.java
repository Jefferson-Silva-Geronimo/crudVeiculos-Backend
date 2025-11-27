package io.github.desafioTecnico.crudVeiculos.service;

import io.github.desafioTecnico.crudVeiculos.dto.LoginRequest;
import io.github.desafioTecnico.crudVeiculos.dto.RegisterDTO;
import io.github.desafioTecnico.crudVeiculos.enums.Role;
import io.github.desafioTecnico.crudVeiculos.model.Usuario;
import io.github.desafioTecnico.crudVeiculos.repository.UsuarioRepository;
import io.github.desafioTecnico.crudVeiculos.security.JWTService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthenticationService {

    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;
    private final JWTService jwtService;

    public AuthenticationService(
            UsuarioRepository repository,
            PasswordEncoder encoder,
            JWTService jwtService
    ){
        this.repository = repository;
        this.encoder = encoder;
        this.jwtService = jwtService;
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

        return jwtService.generateToken(usuario);
    }

    public String login(LoginRequest request){
        Usuario usuario = repository.findByEmail(request.email()).orElseThrow(() -> new RuntimeException("Credenciais Inválidas"));
        if(!encoder.matches(request.senha(), usuario.getSenha())){
            throw new RuntimeException("Credenciais Inválidas");
        }

        return jwtService.generateToken(usuario);
    }
}
