package com.ey.exception;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;

import org.springframework.web.bind.annotation.ControllerAdvice;

import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;

import java.util.Map;

@ControllerAdvice

public class GlobalExceptionHandler {

    // --- Custom Exceptions ---

	  @ExceptionHandler(AccessDeniedException.class)

	    public ResponseEntity<?> handleAccessDenied(AccessDeniedException ex) {

	        return ResponseEntity

	                .status(HttpStatus.FORBIDDEN)

	                .body(Map.of("error", ex.getMessage()));

	    }
    @ExceptionHandler(BadRequestException.class)

    public ResponseEntity<?> handleBadRequest(BadRequestException ex) {

        return ResponseEntity

                .status(HttpStatus.BAD_REQUEST)

                .body(Map.of("error", ex.getMessage()));

    }

    @ExceptionHandler(ResourceNotFoundException.class)

    public ResponseEntity<?> handleNotFound(ResourceNotFoundException ex) {

        return ResponseEntity

                .status(HttpStatus.NOT_FOUND)

                .body(Map.of("error", ex.getMessage()));

    }

  
    // --- Spring Validation Exceptions (DTO @Valid / @Validated) ---

    @ExceptionHandler(MethodArgumentNotValidException.class)

    public ResponseEntity<?> handleValidationErrors(MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(err ->

                errors.put(err.getField(), err.getDefaultMessage()));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);

    }



    // --- Generic Fallback ---

    @ExceptionHandler(Exception.class)

    public ResponseEntity<?> handleGeneral(Exception ex) {

        return ResponseEntity

                .status(HttpStatus.INTERNAL_SERVER_ERROR)

                .body(Map.of("error", "Unexpected error: " + ex.getMessage()));

    }

}
 