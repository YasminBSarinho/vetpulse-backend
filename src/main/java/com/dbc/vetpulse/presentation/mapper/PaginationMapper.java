package com.dbc.vetpulse.presentation.mapper;

import com.dbc.vetpulse.application.dto.PageOutput;
import com.dbc.vetpulse.application.dto.PageQuery;
import com.dbc.vetpulse.presentation.request.PaginationRequest;
import com.dbc.vetpulse.presentation.response.PageResponse;
import org.springframework.stereotype.Component;

@Component
public class PaginationMapper {
    public PageQuery paraQuery(PaginationRequest request, String defaultSortBy){
        return new PageQuery(
                request.page() == null ? 0 : request.page(),
                request.size() == null ? 20 : request.size(),
                request.sortBy() == null || request.sortBy().isBlank() ? defaultSortBy : request.sortBy(),
                request.direction() == null || request.direction().isBlank() ? "asc" : request.direction().toLowerCase()
        );
    }

    public <T> PageResponse<T> paraResponse(PageOutput<T> output) {
        return new PageResponse<>(
                output.conteudo(),
                output.pagina(),
                output.tamanho(),
                output.totalElementos(),
                output.totalPaginas(),
                output.primeiraPagina(),
                output.ultimaPagina()
        );
    }
}
