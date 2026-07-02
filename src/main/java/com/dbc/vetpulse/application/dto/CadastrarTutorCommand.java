package com.dbc.vetpulse.application.dto;

public record CadastrarTutorCommand(
        String nome,
        String email,
        String telefone,
        String senha
) {
}