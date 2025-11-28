package io.github.desafioTecnico.crudVeiculos.dto;

public record ClienteRequestDTO(
        String nome,
        String sobrenome,
        String cpf,
        String telefone,
        Long usuario_id
){
}
