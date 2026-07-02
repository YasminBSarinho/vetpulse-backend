package com.dbc.vetpulse.infrastructure.security;

import com.dbc.vetpulse.application.port.out.CodificadorSenhaPort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BCryptCodificadorSenhaAdapter implements CodificadorSenhaPort {
    private final PasswordEncoder passwordEncoder;

    public BCryptCodificadorSenhaAdapter(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String codificar(String senha) {
        return passwordEncoder.encode(senha);
    }

}
