package com.dbc.vetpulse.application.usecase;

import com.dbc.vetpulse.application.dto.BuscarTutorOutput;
import com.dbc.vetpulse.application.dto.PageOutput;
import com.dbc.vetpulse.application.dto.PageQuery;
import com.dbc.vetpulse.application.port.in.ListarTutoresUseCase;
import com.dbc.vetpulse.application.port.out.TutorRepositoryPort;
import com.dbc.vetpulse.application.port.out.UsuarioRepositoryPort;
import com.dbc.vetpulse.domain.model.Tutor;
import com.dbc.vetpulse.domain.model.Usuario;
import com.dbc.vetpulse.presentation.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ListarTutoresService implements ListarTutoresUseCase {
    private final TutorRepositoryPort tutorRepositoryPort;
    private final UsuarioRepositoryPort usuarioRepositoryPort;

    public ListarTutoresService(TutorRepositoryPort tutorRepositoryPort, UsuarioRepositoryPort usuarioRepositoryPort) {
        this.tutorRepositoryPort = tutorRepositoryPort;
        this.usuarioRepositoryPort = usuarioRepositoryPort;
    }

    @Override
    public PageOutput<BuscarTutorOutput> executar(PageQuery pageQuery) {
        PageOutput<Tutor> paginaTutores =tutorRepositoryPort.listarTodos(pageQuery);

        List<UUID> usuariosIds = paginaTutores.conteudo().stream().map(Tutor::getUsuarioId).toList();

        Map<UUID, Usuario> usuariosPorId = usuarioRepositoryPort.buscarPorIds(usuariosIds).stream().collect(Collectors.toMap(Usuario::getId, Function.identity()));

        List<BuscarTutorOutput> tutores = paginaTutores.conteudo().stream().map(tutor -> criarOutput(tutor, usuariosPorId)).toList();

        return new PageOutput<>(
                tutores,
                paginaTutores.pagina(),
                paginaTutores.tamanho(),
                paginaTutores.totalElementos(),
                paginaTutores.totalPaginas(),
                paginaTutores.primeiraPagina(),
                paginaTutores.ultimaPagina()
        );
    }

    private BuscarTutorOutput criarOutput(Tutor tutor, Map<UUID, Usuario> usuariosMap) {
        Usuario usuario = usuariosMap.get(tutor.getUsuarioId());
        if (usuario == null){
            throw new ResourceNotFoundException("Usuario não encontrado");
        };

        return new BuscarTutorOutput(tutor.getId(), usuario.getId(), usuario.getNome(), usuario.getEmail(), usuario.getTelefone(), usuario.isAtivo());
    }
}
