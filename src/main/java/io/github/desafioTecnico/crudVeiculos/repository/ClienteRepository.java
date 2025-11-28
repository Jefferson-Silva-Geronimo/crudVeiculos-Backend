package io.github.desafioTecnico.crudVeiculos.repository;

import io.github.desafioTecnico.crudVeiculos.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
