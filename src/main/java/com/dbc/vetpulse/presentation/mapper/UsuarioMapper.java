package com.dbc.vetpulse.presentation.mapper;

import com.dbc.vetpulse.domain.model.Usuario;
import com.dbc.vetpulse.infrastructure.persistence.entity.UsuarioEntity;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {
    public UsuarioEntity paraEntity(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário não pode ser nulo");
        }

        UsuarioEntity entity = new UsuarioEntity();

        entity.setId(usuario.getId());
        entity.setNome(usuario.getNome());
        entity.setEmail(usuario.getEmail());
        entity.setTelefone(usuario.getTelefone());
        entity.setSenhaHash(usuario.getSenhaHash());
        entity.setPerfil(usuario.getPerfil());
        entity.setAtivo(usuario.isAtivo());
        entity.setCriadoEm(usuario.getCreatedAt());
        entity.setAtualizadoEm(usuario.getUpdatedAt());

        return entity;
    }

    public static Usuario paraDominio(UsuarioEntity entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entidade de usuário não pode ser nula");
        }

        Usuario usuario = new Usuario();

        usuario.setId(entity.getId());
        usuario.setNome(entity.getNome());
        usuario.setEmail(entity.getEmail());
        usuario.setTelefone(entity.getTelefone());
        usuario.setSenhaHash(entity.getSenhaHash());
        usuario.setPerfil(entity.getPerfil());
        usuario.setAtivo(entity.isAtivo());
        usuario.setCreatedAt(entity.getCriadoEm());
        usuario.setUpdatedAt(entity.getAtualizadoEm());

        return usuario;
    }
}