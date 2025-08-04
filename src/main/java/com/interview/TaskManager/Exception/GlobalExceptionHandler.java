package com.interview.TaskManager.Exception;

import com.fasterxml.jackson.core.JsonParseException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.format.DateTimeParseException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<String> handleBusinessException(BusinessException ex) {
        HttpStatus status = ex.getErrorCode() != null ? ex.getErrorCode() : HttpStatus.BAD_REQUEST;
        String message = ex.getErrorMessage() != null ? ex.getErrorMessage() : ex.getMessage();
        return ResponseEntity.status(status).body(message);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationException(MethodArgumentNotValidException ex) {
        String errorMessage = BusinessException.extractErrorMessage(ex.getBindingResult());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMessage);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<String> handleJsonParseException(HttpMessageNotReadableException ex) {
        String message = ex.getMessage();

        if (message != null && (message.contains("LocalDate") || message.contains("date") || message.contains("time"))) {
            return ResponseEntity.badRequest()
                    .body("Formato de fecha inválido. Use el formato yyyy-MM-dd y asegúrese de que la fecha sea válida");
        }
        return ResponseEntity.badRequest()
                .body("Error en el formato del JSON enviado");
    }

    @ExceptionHandler(DateTimeParseException.class)
    public ResponseEntity<String> handleDateTimeParseException(DateTimeParseException ex) {
        return ResponseEntity.badRequest()
                .body("La fecha ingresada no es válida. Use el formato yyyy-MM-dd con una fecha real");
    }

    @ExceptionHandler(JsonParseException.class)
    public ResponseEntity<String> handleJsonParseException(JsonParseException ex) {
        return ResponseEntity.badRequest()
                .body("Error en el formato del JSON: " + ex.getOriginalMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneralException(Exception ex) {

        System.out.println("Excepción no manejada: " + ex.getClass().getSimpleName());
        System.out.println("Mensaje: " + ex.getMessage());
        ex.printStackTrace();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error interno del servidor");
    }
}