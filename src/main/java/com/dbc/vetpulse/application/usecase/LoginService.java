package com.dbc.vetpulse.application.usecase;

import com.dbc.vetpulse.application.dto.LoginCommand;
import com.dbc.vetpulse.application.dto.LoginOutput;
import com.dbc.vetpulse.application.exception.CredenciaisInvalidasException;
import com.dbc.vetpulse.application.port.in.LoginUseCase;
import com.dbc.vetpulse.application.port.out.TokenPort;
import com.dbc.vetpulse.application.port.out.UsuarioRepositoryPort;
import com.dbc.vetpulse.application.port.out.VerificadorSenhaPort;
import com.dbc.vetpulse.domain.model.Usuario;
import org.springframework.stereotype.Service;

@Service
public class LoginService implements LoginUseCase {
    private final UsuarioRepositoryPort usuarioRepositoryPort;
    private final VerificadorSenhaPort verificadorSenhaPort;
    private final TokenPort tokenPort;

    public LoginService(UsuarioRepositoryPort usuarioRepositoryPort, VerificadorSenhaPort verificadorSenhaPort, TokenPort tokenPort) {
        this.usuarioRepositoryPort = usuarioRepositoryPort;
        this.verificadorSenhaPort = verificadorSenhaPort;
        this.tokenPort = tokenPort;
    }

    @Override
    public LoginOutput executar(LoginCommand loginCommand) {
        String emailNormalizado = loginCommand.email().trim().toLowerCase();

        Usuario usuario = usuarioRepositoryPort.buscarPorEmail(emailNormalizado).orElseThrow(CredenciaisInvalidasException:: new);

        if (!usuario.isAtivo()) { throw new CredenciaisInvalidasException();}

        if (!verificadorSenhaPort.valida(loginCommand.senha(), usuario.getSenhaHash())){
            throw new CredenciaisInvalidasException();
        }

        String tokenUsuario = tokenPort.gerarAccessToken(usuario);

        return new LoginOutput(tokenUsuario);

    }
}
