package io.github.desafioTecnico.crudVeiculos.dto;

public record ClienteResponseDTO(
        Long id,
        String nome,
        String sobrenome,
        String cpf,
        String telefone,
        Long usuario_id
){
}
