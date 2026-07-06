package com.dbc.vetpulse.application.port.out;

public interface VerificadorSenhaPort {
    boolean valida(String senhaRecebida, String senhaHash);
}
