package com.dbc.vetpulse.application.port.out;

import com.dbc.vetpulse.domain.model.Usuario;

import java.util.UUID;

public interface TokenPort {
    //String gerarRefreshToken(Usuario usuario);

    String gerarAccessToken(Usuario usuario);

    boolean tokenValido(String token);

    UUID extrairUsuario(String token);
}
