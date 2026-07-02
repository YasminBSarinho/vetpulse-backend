package com.dbc.vetpulse.application.usecase;

import com.dbc.vetpulse.application.dto.BuscarTutorOutput;
import com.dbc.vetpulse.application.port.in.BuscarTutorPorIdUseCase;
import com.dbc.vetpulse.application.port.out.TutorRepositoryPort;
import com.dbc.vetpulse.application.port.out.UsuarioRepositoryPort;
import com.dbc.vetpulse.domain.model.Tutor;
import com.dbc.vetpulse.domain.model.Usuario;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class BuscarTutorService implements BuscarTutorPorIdUseCase {
    private final TutorRepositoryPort tutorRepositoryPort;
    private final UsuarioRepositoryPort usuarioRepositoryPort;

    public BuscarTutorService(TutorRepositoryPort tutorRepositoryPort, UsuarioRepositoryPort usuarioRepositoryPort) {
        this.tutorRepositoryPort = tutorRepositoryPort;
        this.usuarioRepositoryPort = usuarioRepositoryPort;
    }

    @Override
    public BuscarTutorOutput execurtar(UUID id) {
        Tutor tutor = tutorRepositoryPort.buscarPorID(id);
        Usuario usuario = usuarioRepositoryPort.buscarPorId(tutor.getUsuarioId());

        BuscarTutorOutput tutorOutput = new BuscarTutorOutput(
                tutor.getId(),
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getTelefone(),
                usuario.isAtivo()
        );

        return tutorOutput;
    }
}
