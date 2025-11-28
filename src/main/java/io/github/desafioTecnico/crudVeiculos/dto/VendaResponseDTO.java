package io.github.desafioTecnico.crudVeiculos.dto;

import java.time.LocalDateTime;

public record VendaResponseDTO(
        Long id,
        Long cliente_id,
        String clienteNome,
        Long veiculo_id,
        String veiculoMarca,
        String veiculoModelo,
        Double precoFinal,
        LocalDateTime dataVenda
){
}
