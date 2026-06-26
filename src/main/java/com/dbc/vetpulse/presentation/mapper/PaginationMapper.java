package com.dbc.vetpulse.presentation.mapper;

import com.dbc.vetpulse.application.dto.PageQuery;
import com.dbc.vetpulse.presentation.request.PaginationRequest;
import org.springframework.stereotype.Component;

@Component
public class PaginationMapper {
    public PageQuery toPageQuery(PaginationRequest request, String defaultSortBy){
        return new PageQuery(
                request.page() == null ? 0 : request.page(),
                request.size() == null ? 20 : request.size(),
                request.sortBy() == null || request.sortBy().isBlank()
                        ? defaultSortBy
                        : request.sortBy(),
                request.direction() == null || request.direction().isBlank()
                        ? "asc"
                        : request.direction().toLowerCase()
        );
    }
}
