package com.dbc.vetpulse.application.dto;

public record LoginCommand(
        String email,
        String senha
) {
}
