package com.dbc.vetpulse.application.port.in;

import com.dbc.vetpulse.application.dto.CadastrarTutorCommand;
import com.dbc.vetpulse.application.dto.CadastrarTutorOutput;

public interface CadastrarTutorUseCase {

    CadastrarTutorOutput executar(CadastrarTutorCommand command);
}