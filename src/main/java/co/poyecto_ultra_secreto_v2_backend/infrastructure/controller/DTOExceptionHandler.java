package co.poyecto_ultra_secreto_v2_backend.infrastructure.controller;

import co.poyecto_ultra_secreto_v2_backend.application.service.AppProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@RequiredArgsConstructor
public class DTOExceptionHandler {

    private final AppProperties appProperties;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach((error) -> {
            String fieldName = error.getField();
            String errorMessage = error.getDefaultMessage();

            if(error.getField().equals("nombre")) {
                errorMessage = appProperties.getErrorUserFirstNameBlankOrNull();
            }

            if(error.getField().equals("apellido")) {
                errorMessage = appProperties.getErrorUserLastNameBlankOrNull();
            }

            errors.put(fieldName, errorMessage);
        });

        return ResponseEntity.badRequest().body(errors);
    }
}