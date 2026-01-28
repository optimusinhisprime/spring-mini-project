package com.example.springminiproject.model;

import java.time.Instant;

public record ErrorResponse(
        String error,
        int status,
        Instant timestamp
) {}
