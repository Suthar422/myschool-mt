package com.my.school.exception;
import com.my.school.dto.ApiError;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateSchoolException.class)
    public ResponseEntity<ApiError> handleDuplicateSchool(
            DuplicateSchoolException ex) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ApiError(
                        409,
                        "CONFLICT",
                        ex.getMessage(),
                        Instant.now()
                ));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiError> handleDataConflict(
            DataIntegrityViolationException ex) {

        // Log the detailed exception internally.
        // Do not expose SQL errors to API clients.

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ApiError(
                        409,
                        "CONFLICT",
                        "Registration conflicts with an existing record",
                        Instant.now()
                ));
    }
}
