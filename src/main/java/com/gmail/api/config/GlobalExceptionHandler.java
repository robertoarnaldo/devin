package com.gmail.api.config;

import com.google.api.client.googleapis.json.GoogleJsonResponseException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.IOException;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(GoogleJsonResponseException.class)
    public ResponseEntity<Map<String, Object>> handleGoogleApiException(GoogleJsonResponseException ex) {
        Map<String, Object> body = Map.of(
                "error", "Erro na API do Gmail",
                "message", ex.getDetails() != null ? ex.getDetails().getMessage() : ex.getMessage(),
                "status", ex.getStatusCode()
        );
        return ResponseEntity.status(ex.getStatusCode()).body(body);
    }

    @ExceptionHandler(IOException.class)
    public ResponseEntity<Map<String, Object>> handleIOException(IOException ex) {
        Map<String, Object> body = Map.of(
                "error", "Erro de comunicacao",
                "message", ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGenericException(Exception ex) {
        Map<String, Object> body = Map.of(
                "error", "Erro interno",
                "message", ex.getMessage() != null ? ex.getMessage() : "Erro desconhecido"
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }
}
