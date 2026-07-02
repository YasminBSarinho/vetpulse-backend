package com.dbc.vetpulse.application.port.in;

import com.dbc.vetpulse.application.dto.BuscarTutorOutput;

import java.util.UUID;

public interface BuscarTutorPorIdUseCase {
    BuscarTutorOutput execurtar(UUID id);

}
