package com.dbc.vetpulse.presentation.controller;

import com.dbc.vetpulse.application.dto.*;
import com.dbc.vetpulse.application.port.in.BuscarTutorPorIdUseCase;
import com.dbc.vetpulse.application.port.in.CadastrarTutorUseCase;
import com.dbc.vetpulse.application.port.in.DeletarTutorUseCase;
import com.dbc.vetpulse.application.port.in.ListarTutoresUseCase;
import com.dbc.vetpulse.presentation.mapper.PaginationMapper;
import com.dbc.vetpulse.presentation.request.CadastroTutorRequest;
import com.dbc.vetpulse.presentation.request.PaginationRequest;
import com.dbc.vetpulse.presentation.response.PageResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tutores")
public class TutorController {

    private final CadastrarTutorUseCase cadastrarTutorUseCase;
    private final ListarTutoresUseCase listarTutoresUseCase;
    private final BuscarTutorPorIdUseCase buscarTutorPorIdUseCase;
    private final DeletarTutorUseCase deletarTutorUseCase;
    private final PaginationMapper paginationMapper;

    public TutorController(CadastrarTutorUseCase cadastrarTutorUseCase, ListarTutoresUseCase listarTutoresUseCase, BuscarTutorPorIdUseCase buscarTutorPorIdUseCase, DeletarTutorUseCase deletarTutorUseCase, PaginationMapper paginationMapper) {
        this.cadastrarTutorUseCase = cadastrarTutorUseCase;
        this.listarTutoresUseCase = listarTutoresUseCase;
        this.buscarTutorPorIdUseCase = buscarTutorPorIdUseCase;
        this.deletarTutorUseCase = deletarTutorUseCase;
        this.paginationMapper = paginationMapper;
    }

    @PostMapping
    public ResponseEntity<CadastrarTutorOutput> cadastrar(@Valid @RequestBody CadastroTutorRequest request) {
        CadastrarTutorCommand command = new CadastrarTutorCommand(request.nome(), request.email(), request.telefone(), request.senha());

        CadastrarTutorOutput output = cadastrarTutorUseCase.executar(command);

        return ResponseEntity.status(HttpStatus.CREATED).body(output);
    }

    @GetMapping
    public ResponseEntity<PageResponse<BuscarTutorOutput>> listar(@Valid @ModelAttribute PaginationRequest paginationRequest) {
        PageQuery pageQuery = paginationMapper.paraQuery(paginationRequest, "id");

        PageOutput<BuscarTutorOutput> output = listarTutoresUseCase.executar(pageQuery);

        return ResponseEntity.ok(paginationMapper.paraResponse(output));

    }

    @GetMapping("/{id}")
    public ResponseEntity<BuscarTutorOutput> buscarPotId(@PathVariable UUID id){
        BuscarTutorOutput output = buscarTutorPorIdUseCase.execurtar(id);
        return ResponseEntity.ok(output);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deletarTutor(@PathVariable UUID id){
        deletarTutorUseCase.executar(id);
        return ResponseEntity.ok().build();

    }

}