package io.github.desafioTecnico.crudVeiculos.dto;

public record UsuarioResponseDTO(
    Long id,
    String email,
    String senha,
    String role,
    boolean ativo
){
}
