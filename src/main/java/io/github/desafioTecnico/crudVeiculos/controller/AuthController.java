package io.github.desafioTecnico.crudVeiculos.controller;

import io.github.desafioTecnico.crudVeiculos.dto.LoginRequest;
import io.github.desafioTecnico.crudVeiculos.dto.LoginResponseDTO;
import io.github.desafioTecnico.crudVeiculos.dto.RegisterDTO;
import io.github.desafioTecnico.crudVeiculos.dto.UsuarioResponseDTO;
import io.github.desafioTecnico.crudVeiculos.model.Usuario;
import io.github.desafioTecnico.crudVeiculos.service.AuthenticationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthenticationService auth;

    public AuthController(AuthenticationService auth){
        this.auth = auth;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@Valid @RequestBody RegisterDTO request){
        String token = auth.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("token", token));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequest request){
        LoginResponseDTO response = auth.login(request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
        auth.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping()
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UsuarioResponseDTO>> getAll(){
        List<UsuarioResponseDTO> usuarios = auth.listarUsers();
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> getUser(@PathVariable Long id){
        UsuarioResponseDTO usuario = auth.getUser(id);
        return ResponseEntity.ok(usuario);
    }
}
