package io.github.desafioTecnico.crudVeiculos.repository;

import io.github.desafioTecnico.crudVeiculos.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {
}
