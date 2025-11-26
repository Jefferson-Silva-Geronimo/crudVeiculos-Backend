package io.github.desafioTecnico.crudVeiculos.dto;

public record VeiculoRequestDTO(
        String marca,
        String modelo,
        int ano,
        String placa,
        Double preco
){
}
