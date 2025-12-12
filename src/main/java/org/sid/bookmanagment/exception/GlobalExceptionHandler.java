package org.sid.bookmanagment.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

// This annotation tells Spring that this class will handle exceptions
// thrown by all controllers (global level).
@RestControllerAdvice
public class GlobalExceptionHandler {

    // This method runs automatically when a @Valid validation error occurs.
    // For example: @NotBlank, @Min, @Size validation failures.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidationErrors(MethodArgumentNotValidException ex) {

        // This map will store fieldName -> errorMessage
        Map<String, String> validationErrors = new HashMap<>();

        // Loop through all validation errors and extract:
        // - the field name that caused the error
        // - the validation message defined in the DTO
        ex.getBindingResult().getFieldErrors().forEach(error ->
                validationErrors.put(error.getField(), error.getDefaultMessage())
        );

        // Create an ApiError object that contains:
        // - a generic message ("Validation failed")
        // - the HTTP status code
        // - timestamp
        // - map of validation errors
        ApiError apiError = new ApiError(
                "Validation failed",
                HttpStatus.BAD_REQUEST.value(),
                LocalDateTime.now(),
                validationErrors
        );

        // Return HTTP 400 (Bad Request) with our custom ApiError object
        return ResponseEntity.badRequest().body(apiError);
    }

    // This method handles ANY RuntimeException thrown in your backend.
    // Examples: new IllegalArgumentException(), new BookNotFoundException(), etc.
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiError> handleRuntime(RuntimeException ex) {

        // Create a simple ApiError without field-level validation errors
        ApiError apiError = new ApiError(
                ex.getMessage(),                 // Error message from exception
                HttpStatus.BAD_REQUEST.value(),  // Status code = 400
                LocalDateTime.now(),             // Timestamp
                null                             // No field-specific errors
        );

        // Return the error response
        return ResponseEntity.badRequest().body(apiError);
    }
}
