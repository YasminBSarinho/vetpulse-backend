package com.dbc.vetpulse.application.dto;

import com.dbc.vetpulse.domain.enums.PerfilUsuario;

import java.util.UUID;

public record CadastrarTutorOutput(
        UUID id,
        String nome,
        String email,
        String telefone,
        PerfilUsuario perfil,
        boolean ativo
) {
}
