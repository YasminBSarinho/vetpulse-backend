package com.dbc.vetpulse.infrastructure.persistence.repository;

import com.dbc.vetpulse.infrastructure.persistence.entity.TutorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TutorRepository extends JpaRepository<TutorEntity, UUID> {
}
