package com.example.demo.exception;

public class InvalidProjectDatesException extends RuntimeException {

    public InvalidProjectDatesException(String message) {
        super(message);
    }
}
