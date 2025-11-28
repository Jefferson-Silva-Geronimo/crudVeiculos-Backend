package io.github.desafioTecnico.crudVeiculos.dto;

import io.github.desafioTecnico.crudVeiculos.enums.StatusVenda;

public record VeiculoResponseDTO(
        Long id,
        String marca,
        String modelo,
        int ano,
        String placa,
        Double preco,
        StatusVenda status
){
}
