package com.dbc.vetpulse.application.port.in;

import com.dbc.vetpulse.application.dto.LoginCommand;
import com.dbc.vetpulse.application.dto.LoginOutput;

public interface LoginUseCase {
    LoginOutput executar(LoginCommand loginCommand);
}
