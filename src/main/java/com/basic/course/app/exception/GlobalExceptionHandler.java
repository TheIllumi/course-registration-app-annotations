// ============================================================
// File: GlobalExceptionHandler.java
// Package: com.basic.course.app.exception
// ============================================================

package com.basic.course.app.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // ---------- Not Found ----------
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleStudentNotFound(StudentNotFoundException ex, WebRequest request) {
        return new ResponseEntity<>(error(
                HttpStatus.NOT_FOUND, "Not Found", ex.getMessage(), pathOf(request)), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CourseNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCourseNotFound(CourseNotFoundException ex, WebRequest request) {
        return new ResponseEntity<>(error(
                HttpStatus.NOT_FOUND, "Not Found", ex.getMessage(), pathOf(request)), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(RegistrationNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleRegistrationNotFound(RegistrationNotFoundException ex, WebRequest request) {
        return new ResponseEntity<>(error(
                HttpStatus.NOT_FOUND, "Not Found", ex.getMessage(), pathOf(request)), HttpStatus.NOT_FOUND);
    }

    // ---------- Business Rule / Validation ----------
    @ExceptionHandler(BusinessRuleViolationException.class)
    public ResponseEntity<ErrorResponse> handleBusinessRuleViolation(BusinessRuleViolationException ex, WebRequest request) {
        return new ResponseEntity<>(error(
                HttpStatus.BAD_REQUEST, "Bad Request", ex.getMessage(), pathOf(request)), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(err -> {
            String field = (err instanceof FieldError fe) ? fe.getField() : err.getObjectName();
            errors.put(field, err.getDefaultMessage());
        });
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleNotReadable(HttpMessageNotReadableException ex, WebRequest request) {
        String msg = "Malformed JSON request body";
        return new ResponseEntity<>(error(
                HttpStatus.BAD_REQUEST, "Bad Request", msg, pathOf(request)), HttpStatus.BAD_REQUEST);
    }

    // ---------- Fallback ----------
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGlobalException(Exception ex, WebRequest request) {
        return new ResponseEntity<>(error(
                HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error", ex.getMessage(), pathOf(request)),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // ---------- Helpers ----------
    private static ErrorResponse error(HttpStatus status, String error, String message, String path) {
        return new ErrorResponse(LocalDateTime.now(), status.value(), error, message, path);
    }

    private static String pathOf(WebRequest request) {
        // request.getDescription(false) -> "uri=/api/xyz"
        return request.getDescription(false).replace("uri=", "");
    }
}