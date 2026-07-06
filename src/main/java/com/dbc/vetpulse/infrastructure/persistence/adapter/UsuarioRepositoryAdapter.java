package com.dbc.vetpulse.infrastructure.persistence.adapter;

import com.dbc.vetpulse.application.port.out.UsuarioRepositoryPort;
import com.dbc.vetpulse.domain.model.Usuario;
import com.dbc.vetpulse.infrastructure.persistence.entity.UsuarioEntity;
import com.dbc.vetpulse.presentation.exception.ResourceNotFoundException;
import com.dbc.vetpulse.presentation.mapper.UsuarioMapper;
import com.dbc.vetpulse.infrastructure.persistence.repository.UsuarioRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class UsuarioRepositoryAdapter implements UsuarioRepositoryPort {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    public UsuarioRepositoryAdapter(
            UsuarioRepository usuarioRepository,
            UsuarioMapper usuarioMapper
    ) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioMapper = usuarioMapper;
    }

    @Override
    public boolean existePorEmail(String email) {
        return usuarioRepository.existsByEmailIgnoreCase(email);
    }

    @Override
    public Usuario salvar(Usuario usuario) {
        UsuarioEntity usuarioEntity =
                usuarioMapper.paraEntity(usuario);

        UsuarioEntity usuarioEntitySalvo =
                usuarioRepository.save(usuarioEntity);

        return usuarioMapper.paraDominio(usuarioEntitySalvo);
    }

    @Override
    public List<Usuario> buscarPorIds(Collection<UUID> ids) {
        if (ids == null || ids.isEmpty()){
            return List.of();
        }

        return usuarioRepository.findAllById(ids).stream().map(UsuarioMapper::paraDominio).toList();
    }

    @Override
    public Usuario buscarPorId(UUID id) {
        UsuarioEntity usuarioEntity = usuarioRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Usuario não encontrado"));
        return UsuarioMapper.paraDominio(usuarioEntity);
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmailIgnoreCase(email).map(UsuarioMapper::paraDominio);
    }
}
