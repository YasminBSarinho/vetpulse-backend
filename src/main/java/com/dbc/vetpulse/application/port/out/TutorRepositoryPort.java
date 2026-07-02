package com.dbc.vetpulse.application.port.out;

import com.dbc.vetpulse.application.dto.PageOutput;
import com.dbc.vetpulse.application.dto.PageQuery;
import com.dbc.vetpulse.domain.model.Tutor;

import java.util.UUID;

public interface TutorRepositoryPort {
    Tutor salvar(Tutor tutor);

    PageOutput<Tutor> listarTodos(PageQuery pageQuery);

    Tutor buscarPorID(UUID id);
}