package com.e_commerce.product.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String,Object>> notFound(ResourceNotFoundException ex, HttpServletRequest request) { return body(HttpStatus.NOT_FOUND, ex.getMessage(), request); }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> validation(MethodArgumentNotValidException ex, HttpServletRequest request) {
        String message = ex.getBindingResult().getFieldErrors().stream().findFirst().map(e -> e.getField()+": "+e.getDefaultMessage()).orElse("Validation failed");
        return body(HttpStatus.BAD_REQUEST, message, request);
    }

    private ResponseEntity<Map<String,Object>> body(HttpStatus status, String message, HttpServletRequest request) {
        Map<String,Object> map = new HashMap<>(); map.put("timestamp",Instant.now()); map.put("status",status.value()); map.put("error",status.getReasonPhrase()); map.put("message",message); map.put("path",request.getRequestURI());
        return ResponseEntity.status(status).body(map);
    }
}
