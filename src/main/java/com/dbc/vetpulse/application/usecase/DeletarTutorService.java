package com.dbc.vetpulse.application.usecase;

import com.dbc.vetpulse.application.port.in.DeletarTutorUseCase;
import com.dbc.vetpulse.application.port.out.TutorRepositoryPort;
import com.dbc.vetpulse.application.port.out.UsuarioRepositoryPort;
import com.dbc.vetpulse.domain.model.Tutor;
import com.dbc.vetpulse.domain.model.Usuario;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DeletarTutorService implements DeletarTutorUseCase {
    private final TutorRepositoryPort tutorRepositoryPort;
    private final UsuarioRepositoryPort usuarioRepositoryPort;

    public DeletarTutorService(TutorRepositoryPort tutorRepositoryPort, UsuarioRepositoryPort usuarioRepositoryPort) {
        this.tutorRepositoryPort = tutorRepositoryPort;
        this.usuarioRepositoryPort = usuarioRepositoryPort;
    }

    @Override
    public void executar(UUID id) {
        Tutor tutor = tutorRepositoryPort.buscarPorID(id);
        Usuario usuario = usuarioRepositoryPort.buscarPorId(tutor.getUsuarioId());
        usuario.setAtivo(false);

        usuarioRepositoryPort.salvar(usuario);
    }
}
