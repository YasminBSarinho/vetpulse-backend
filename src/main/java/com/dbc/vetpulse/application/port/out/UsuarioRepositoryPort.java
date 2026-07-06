package com.dbc.vetpulse.application.port.out;

import com.dbc.vetpulse.domain.model.Usuario;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UsuarioRepositoryPort {

    boolean existePorEmail(String email);

    Usuario salvar(Usuario usuario);

    List<Usuario> buscarPorIds(Collection<UUID> ids);

    Usuario buscarPorId(UUID id);

    Optional<Usuario> buscarPorEmail(String email);
}