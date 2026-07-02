package com.dbc.vetpulse.presentation.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest (
    @NotBlank(message = "O e-mail é obrigatório")
    @Email(message = "O e-mail possui formato inválido")
    String email,

    @NotBlank(message = "A senha é obrigatória")
    @Size(min = 8, message = "A senha deve possuir pelo menos 8 caracteres")
    String senha
){
}
