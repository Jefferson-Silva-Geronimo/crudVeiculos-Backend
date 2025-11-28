package io.github.desafioTecnico.crudVeiculos.dto;

public record RegisterDTO(
        String email,
        String senha,
        String nome,
        String sobrenome,
        String cpf,
        String telefone
){
}
