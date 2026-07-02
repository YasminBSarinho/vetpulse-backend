package com.dbc.vetpulse.presentation.mapper;

import com.dbc.vetpulse.domain.model.Tutor;
import com.dbc.vetpulse.infrastructure.persistence.entity.TutorEntity;
import org.springframework.stereotype.Component;

@Component
public class TutorMapper {
    public TutorEntity paraEntity(
            Tutor tutor
    ) {
        return new TutorEntity(
                tutor.getId(),
                tutor.getUsuarioId(),
                tutor.getCriadoEm(),
                tutor.getAtualizadoEm()
        );
    }

    public Tutor paraDominio(TutorEntity entity) {
        return new Tutor(
                entity.getId(),
                entity.getUsuarioId(),
                entity.getCriadoEm(),
                entity.getAtualizadoEm()
        );
    }
}
