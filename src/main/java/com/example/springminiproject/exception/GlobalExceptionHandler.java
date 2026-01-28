package com.example.springminiproject.exception;

import com.example.springminiproject.model.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {
    public ErrorResponse handleExternalApiException(ExternalApiException ex){
        return new ErrorResponse(ex.getMessage(), HttpStatus.BAD_GATEWAY.value(), Instant.now()
        );
    }
}
