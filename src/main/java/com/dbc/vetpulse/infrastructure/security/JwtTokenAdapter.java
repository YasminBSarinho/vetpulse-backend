package com.dbc.vetpulse.infrastructure.security;

import com.dbc.vetpulse.application.port.out.TokenPort;
import com.dbc.vetpulse.domain.model.Usuario;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.time.Instant;
import java.util.Date;
import java.util.UUID;

@Component
public class JwtTokenAdapter implements TokenPort {
    private final byte[] chaveSecreta;
    private final long accessTokenExpiration;

    public JwtTokenAdapter(
            @Value("${jwt.secret}") String chaveSecreta,
            @Value("${jwt.access-token-expiration}") long accessTokenExpiration
    ) {
        this.chaveSecreta = chaveSecreta.getBytes(StandardCharsets.UTF_8);
        this.accessTokenExpiration = accessTokenExpiration;
    }

    @Override
    public String gerarAccessToken(Usuario usuario) {
        Instant agora = Instant.now();
        Instant expiracao = agora.plusMillis(accessTokenExpiration);

        JWTClaimsSet claims = new JWTClaimsSet.Builder()
                .subject(usuario.getId().toString())
                .claim("email", usuario.getEmail())
                .claim("perfil", usuario.getPerfil().name())
                .issueTime(Date.from(agora))
                .expirationTime(Date.from(expiracao))
                .build();

        SignedJWT signedJWT = new SignedJWT(new JWSHeader(JWSAlgorithm.HS256), claims);

        try {
            signedJWT.sign(new MACSigner(chaveSecreta));

            return signedJWT.serialize();
        } catch (JOSEException exception) {
            throw new IllegalStateException(
                    "Não foi possível gerar o token",
                    exception
            );
        }
    }

    @Override
    public boolean tokenValido(String token) {
        try {
            SignedJWT signedJWT = SignedJWT.parse(token);

            boolean assinaturaValida = signedJWT.verify(new MACVerifier(chaveSecreta));

            Date expiracao = signedJWT.getJWTClaimsSet().getExpirationTime();

            boolean naoExpirou = expiracao != null && expiracao.after(new Date());

            return assinaturaValida && naoExpirou;

        } catch (ParseException | JOSEException exception) {
            return false;
        }
    }

    @Override
    public UUID extrairUsuario(String token) {
        if (!tokenValido(token)){
            throw new IllegalArgumentException("Token inválido ou expirado");
        }

        try {
            String usuarioId = SignedJWT.parse(token).getJWTClaimsSet().getSubject();

            return UUID.fromString(usuarioId);

        } catch (ParseException | IllegalArgumentException exception) {
            throw new IllegalArgumentException(
                    "Não foi possível extrair o usuário do token",
                    exception
            );
        }
    }
}
