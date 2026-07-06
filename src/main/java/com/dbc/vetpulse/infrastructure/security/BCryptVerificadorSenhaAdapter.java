package com.dbc.vetpulse.infrastructure.security;

import com.dbc.vetpulse.application.port.out.VerificadorSenhaPort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BCryptVerificadorSenhaAdapter implements VerificadorSenhaPort {
    private final PasswordEncoder passwordEncoder;

    public BCryptVerificadorSenhaAdapter(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public boolean valida(String senhaRecebida, String senhaHash) {
        return passwordEncoder.matches(senhaRecebida, senhaHash);
    }
}

