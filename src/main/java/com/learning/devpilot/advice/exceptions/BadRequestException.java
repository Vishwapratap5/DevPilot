package com.learning.devpilot.advice.exceptions;



public class BadRequestException extends RuntimeException {

    public BadRequestException(String reason) {
        super(reason);
    }
}
