package com.example.demo.exception;

public class InvalidProjectOwnerException extends RuntimeException {

    public InvalidProjectOwnerException(String message) {
        super(message);
    }
}
