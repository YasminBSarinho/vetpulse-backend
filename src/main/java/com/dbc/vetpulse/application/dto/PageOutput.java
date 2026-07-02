package com.dbc.vetpulse.application.dto;

import java.util.List;

public record PageOutput<T>(
        List<T> conteudo,
        int pagina,
        int tamanho,
        long totalElementos,
        int totalPaginas,
        boolean primeiraPagina,
        boolean ultimaPagina
) {
}
