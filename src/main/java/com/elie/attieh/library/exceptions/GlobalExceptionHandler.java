package com.elie.attieh.library.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;

import jakarta.servlet.http.HttpServletRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<Map<String, String>> handleValidationExceptions(
      MethodArgumentNotValidException ex) {
    Map<String, String> errors = new HashMap<>();
    ex.getBindingResult().getAllErrors().forEach((error) -> {
      String fieldName = ((FieldError) error).getField();
      String errorMessage = error.getDefaultMessage();
      errors.put(fieldName, errorMessage);
    });
    return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(MethodArgumentTypeMismatchException.class)
  public ResponseEntity<CustomErrorResponse> handleMethodArgumentTypeMismatchException(
      MethodArgumentTypeMismatchException ex, HttpServletRequest request) {
    CustomErrorResponse errorResponse = new CustomErrorResponse(LocalDateTime.now(), HttpStatus.BAD_REQUEST.value(),
        "Type Mismatch",
        ex.getMessage(),
        request.getRequestURI());
    return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);

  }

  @ExceptionHandler(ResponseStatusException.class)
  public ResponseEntity<CustomErrorResponse> handleResponseStatusException(
      ResponseStatusException ex, HttpServletRequest request) {
    CustomErrorResponse errorResponse = new CustomErrorResponse(
        LocalDateTime.now(),
        ex.getStatusCode().value(),
        ((HttpStatus) ex.getStatusCode()).getReasonPhrase(),
        ex.getReason(),
        request.getRequestURI());
    return new ResponseEntity<>(errorResponse, ex.getStatusCode());
  }
}
