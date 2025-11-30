package io.github.desafioTecnico.crudVeiculos.repository;

import io.github.desafioTecnico.crudVeiculos.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Optional<Cliente> findByUsuarioId(Long usuarioId);
}

