package com.learning.devpilot.advice.exceptions;



import com.learning.devpilot.advice.globalApiResponseHandler.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiResponse<?>> handleBadRequestException(BadRequestException exception) {

        CustomErrorResponse error=getResponse(HttpStatus.BAD_REQUEST,
                exception.getMessage(),
                "Invalid Request");

        return new ResponseEntity<>(buildErrorResponse(error),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleResourceNotFoundException(ResourceNotFoundException exception) {
        CustomErrorResponse error=getResponse(HttpStatus.NOT_FOUND,
                exception.getMessage(),
                "Resource Not Found / Not exist");

        return new ResponseEntity<>(buildErrorResponse(error),
                HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleValidation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .orElse("Validation failed");

        CustomErrorResponse error=getResponse(HttpStatus.BAD_REQUEST,
                message,
                "Fields are not handled Correctly");

        return new ResponseEntity<>(buildErrorResponse(error),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleGeneric(Exception exception) {
        exception.printStackTrace();
        CustomErrorResponse error=getResponse(HttpStatus.INTERNAL_SERVER_ERROR,
                "An unexpected error occurred",
                "Unexpected Error");

        return new ResponseEntity<>(buildErrorResponse(error),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }


    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiResponse<?>> handleUnauthorizedException( UnauthorizedException exception) {
        CustomErrorResponse error=getResponse(HttpStatus.UNAUTHORIZED,
                exception.getMessage(),
                "Please login first");

        return new ResponseEntity<>(buildErrorResponse(error),
                HttpStatus.UNAUTHORIZED);
    }


    private CustomErrorResponse getResponse(HttpStatus status, String reason,String message) {

        Instant timestamp = Instant.now();
        return CustomErrorResponse.builder()
                .message(message)
                .reason(reason)
                .timestamp(timestamp)
                .status(status)
                .build();
    }

    private ApiResponse<?> buildErrorResponse(CustomErrorResponse error) {

        Instant now = Instant.now();

        return new ApiResponse<>(
                false,
                "Error",
                null,
                now,
                error
        );
    }


}
