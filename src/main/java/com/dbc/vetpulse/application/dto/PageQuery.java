package com.dbc.vetpulse.application.dto;

public record PageQuery(
        int pagina,
        int tamanho,
        String sortBy,
        String direction
) {
}
