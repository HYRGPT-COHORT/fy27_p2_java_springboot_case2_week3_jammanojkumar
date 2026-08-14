package com.example.demo.exception;

public class InvalidIssueDatesException extends RuntimeException {

    public InvalidIssueDatesException(String message) {
        super(message);
    }
}
