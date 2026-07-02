package com.dbc.vetpulse.domain.model;

import java.time.OffsetDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Tutor {
    private UUID id;
    private UUID usuarioId;
    private OffsetDateTime criadoEm;
    private OffsetDateTime atualizadoEm;
}
