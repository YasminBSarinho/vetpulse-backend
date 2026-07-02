package com.dbc.vetpulse.application.port.in;

import com.dbc.vetpulse.application.dto.BuscarTutorOutput;

import java.util.UUID;

public interface DeletarTutorUseCase {
    void executar(UUID id);
}
