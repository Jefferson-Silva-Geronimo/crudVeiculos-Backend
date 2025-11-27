package io.github.desafioTecnico.crudVeiculos.security;

import io.github.desafioTecnico.crudVeiculos.enums.Role;
import io.github.desafioTecnico.crudVeiculos.model.Usuario;
import io.github.desafioTecnico.crudVeiculos.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminInitializer {

    @Bean
    CommandLineRunner initAdmin(UsuarioRepository repository, PasswordEncoder encoder){
        return args -> {
            if(repository.findByEmail("admin@teste.com").isEmpty()){
                Usuario admin = new Usuario();
                admin.setEmail("admin@teste.com");
                admin.setSenha(encoder.encode("123456"));
                admin.setRole(Role.ROLE_ADMIN);
                admin.setAtivo(true);
                repository.save(admin);
                System.out.println("Admin criado!");
            }else{
                System.out.println("Admin já existe!");
            }
        };
    }
}
