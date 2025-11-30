package io.github.desafioTecnico.crudVeiculos.dto;

public record LoginResponseDTO(
        String token,
        String role,
        Long id,
        String email
){
}
