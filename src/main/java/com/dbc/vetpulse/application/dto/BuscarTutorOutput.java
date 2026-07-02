package com.dbc.vetpulse.application.dto;

import java.util.UUID;

public record BuscarTutorOutput(
        UUID tutorId,
        UUID usuarioId,
        String nome,
        String email,
        String telefone,
        boolean ativo
) {
}
