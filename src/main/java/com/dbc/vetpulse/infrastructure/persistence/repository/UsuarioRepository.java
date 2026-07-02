package com.dbc.vetpulse.infrastructure.persistence.repository;

import com.dbc.vetpulse.infrastructure.persistence.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, UUID> {
    boolean existsByEmailIgnoreCase(String email);
}
