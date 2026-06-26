package com.dbc.vetpulse.application.dto;

public record PageQuery(
        int page,
        int size,
        String sortBy,
        String direction
) {
}
