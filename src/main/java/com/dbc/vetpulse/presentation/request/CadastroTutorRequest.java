package com.dbc.vetpulse.presentation.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CadastroTutorRequest(
        @NotBlank(message = "O nome é obrigatório")
        @Size(min = 3, max = 200)
        String nome,

        @NotBlank(message = "O e-mail é obrigatório")
        @Email(message = "O e-mail possui formato inválido")
        String email,

        String telefone,

        @NotBlank(message = "A senha é obrigatória")
        @Size(min = 8, message = "A senha deve possuir pelo menos 8 caracteres")
        String senha
) {
}
