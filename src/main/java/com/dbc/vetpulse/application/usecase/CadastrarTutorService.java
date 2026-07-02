package com.dbc.vetpulse.application.usecase;

import com.dbc.vetpulse.application.dto.CadastrarTutorCommand;
import com.dbc.vetpulse.application.dto.CadastrarTutorOutput;
import com.dbc.vetpulse.application.port.in.CadastrarTutorUseCase;
import com.dbc.vetpulse.application.port.out.CodificadorSenhaPort;
import com.dbc.vetpulse.application.port.out.TutorRepositoryPort;
import com.dbc.vetpulse.application.port.out.UsuarioRepositoryPort;
import com.dbc.vetpulse.domain.enums.PerfilUsuario;
import com.dbc.vetpulse.domain.exception.EmailJaCadastradoException;
import com.dbc.vetpulse.domain.model.Tutor;
import com.dbc.vetpulse.domain.model.Usuario;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.UUID;

@Service
public class CadastrarTutorService implements CadastrarTutorUseCase {

    private final UsuarioRepositoryPort usuarioRepository;
    private final TutorRepositoryPort tutorRepository;
    private final CodificadorSenhaPort codificadorSenha;

    public CadastrarTutorService(
            UsuarioRepositoryPort usuarioRepository,
            TutorRepositoryPort tutorRepository,
            CodificadorSenhaPort codificadorSenha
    ) {
        this.usuarioRepository = usuarioRepository;
        this.tutorRepository = tutorRepository;
        this.codificadorSenha = codificadorSenha;
    }

    @Override
    @Transactional
    public CadastrarTutorOutput executar(CadastrarTutorCommand command) {

        if (usuarioRepository.existePorEmail(command.email())) {
            throw new EmailJaCadastradoException(command.email());
        }

        String senhaCodificada = codificadorSenha.codificar(command.senha());

        OffsetDateTime agora = OffsetDateTime.now();

        Usuario usuario = new Usuario(
                UUID.randomUUID(),
                command.nome(),
                command.email(),
                command.telefone(),
                senhaCodificada,
                PerfilUsuario.TUTOR,
                true,
                agora,
                agora
        );

        Usuario usuarioSalvo = usuarioRepository.salvar(usuario);

        Tutor tutor = new Tutor(
                UUID.randomUUID(),
                usuarioSalvo.getId(),
                agora,
                agora
        );

        tutorRepository.salvar(tutor);

        return new CadastrarTutorOutput(
                usuarioSalvo.getId(),
                usuarioSalvo.getNome(),
                usuarioSalvo.getEmail(),
                usuarioSalvo.getTelefone(),
                usuarioSalvo.getPerfil(),
                usuarioSalvo.isAtivo()
        );
    }
}