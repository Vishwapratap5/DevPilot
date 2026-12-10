package com.learning.devpilot.advice.exceptions;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.Instant;

@AllArgsConstructor
@Builder
@Data
public class CustomErrorResponse {
    private String message;
    private HttpStatus status;
    private Instant timestamp;
    private String reason;
}
