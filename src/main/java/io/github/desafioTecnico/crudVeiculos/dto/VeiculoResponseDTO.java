package io.github.desafioTecnico.crudVeiculos.dto;

public record VeiculoResponseDTO(
        Long id,
        String marca,
        String modelo,
        int ano,
        String placa,
        Double preco
){
}
