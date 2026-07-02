package com.dbc.vetpulse.infrastructure.persistence.adapter;

import com.dbc.vetpulse.application.dto.PageOutput;
import com.dbc.vetpulse.application.dto.PageQuery;
import com.dbc.vetpulse.application.port.out.TutorRepositoryPort;
import com.dbc.vetpulse.domain.model.Tutor;
import com.dbc.vetpulse.infrastructure.persistence.entity.TutorEntity;
import com.dbc.vetpulse.presentation.exception.ResourceNotFoundException;
import com.dbc.vetpulse.presentation.mapper.TutorMapper;
import com.dbc.vetpulse.infrastructure.persistence.repository.TutorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;
import java.util.List;
import java.util.UUID;

@Repository
public class TutorRepositoryAdapter implements TutorRepositoryPort {

    private final TutorRepository tutorRepository;
    private final TutorMapper tutorMapper;

    public TutorRepositoryAdapter(
            TutorRepository tutorRepository,
            TutorMapper tutorMapper
    ) {
        this.tutorRepository = tutorRepository;
        this.tutorMapper = tutorMapper;
    }

    @Override
    public Tutor salvar(Tutor tutor) {
        TutorEntity tutorEntity = tutorMapper.paraEntity(tutor);
        TutorEntity tutorEntitySalvo = tutorRepository.save(tutorEntity);

        return tutorMapper.paraDominio(tutorEntitySalvo);
    }

    @Override
    public PageOutput<Tutor> listarTodos(PageQuery pageQuery) {

        PageRequest pageable = PageRequest.of(
                pageQuery.pagina(),
                pageQuery.tamanho()
        );

        Page<TutorEntity> paginaEntity =
                tutorRepository.findAll(pageable);

        List<Tutor> tutores = paginaEntity
                .getContent()
                .stream()
                .map(tutorMapper::paraDominio)
                .toList();

        return new PageOutput<>(
                tutores,
                paginaEntity.getNumber(),
                paginaEntity.getSize(),
                paginaEntity.getTotalElements(),
                paginaEntity.getTotalPages(),
                paginaEntity.isFirst(),
                paginaEntity.isLast()
        );
    }

    @Override
    public Tutor buscarPorID(UUID id) {
        TutorEntity tutorEntity = tutorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Tutor não encontrado"));
        return  tutorMapper.paraDominio(tutorEntity);
    }

}
