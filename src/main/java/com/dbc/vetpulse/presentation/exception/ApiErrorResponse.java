package com.dbc.vetpulse.presentation.exception;

import java.time.OffsetDateTime;

public record ApiErrorResponse(
        String code,
        String message,
        OffsetDateTime dateTime,
        String path
) { }
