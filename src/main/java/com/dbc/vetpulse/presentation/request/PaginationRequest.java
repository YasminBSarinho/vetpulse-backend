package com.dbc.vetpulse.presentation.request;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;

public record PaginationRequest(

        @Min(value = 0, message = "A página não pode ser negativa")
        Integer page,

        @Min(value = 1, message = "O tamanho da página deve ser maior que zero")
        @Max(value = 100, message = "O tamanho máximo da página é 100")
        Integer size,

        String sortBy,

        @Pattern(
                regexp = "(?i)asc|desc",
                message = "A direção deve ser asc ou desc"
        )
        String direction
) {
}