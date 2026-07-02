package com.dbc.vetpulse.domain.model;

import com.dbc.vetpulse.domain.enums.PerfilUsuario;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    private UUID id;
    private String nome;
    private String email;
    private String telefone;
    private String senhaHash;
    private PerfilUsuario perfil;
    private boolean ativo;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
