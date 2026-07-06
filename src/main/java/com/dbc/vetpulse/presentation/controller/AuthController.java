package com.dbc.vetpulse.presentation.controller;

import com.dbc.vetpulse.application.dto.LoginCommand;
import com.dbc.vetpulse.application.dto.LoginOutput;
import com.dbc.vetpulse.application.port.in.LoginUseCase;
import com.dbc.vetpulse.presentation.request.LoginRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth/login")
public class AuthController {
    private final LoginUseCase loginUseCase;

    public AuthController(LoginUseCase loginUseCase) {
        this.loginUseCase = loginUseCase;
    }

    @PostMapping
    public ResponseEntity<LoginOutput> logar(@Valid @RequestBody LoginRequest loginRequest){
        LoginCommand loginCommand = new LoginCommand(loginRequest.email(), loginRequest.senha());

        LoginOutput output = loginUseCase.executar(loginCommand);

        return ResponseEntity.status(HttpStatus.OK).body(output);
    }

}
