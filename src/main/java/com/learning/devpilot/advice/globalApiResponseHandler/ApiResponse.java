package com.learning.devpilot.advice.globalApiResponseHandler;



import com.learning.devpilot.advice.exceptions.CustomErrorResponse;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

@AllArgsConstructor
@Data
public class ApiResponse<T>{

    private boolean success;

    private String message;

    private T data;

    private Instant timestamp;

    private CustomErrorResponse error;

}