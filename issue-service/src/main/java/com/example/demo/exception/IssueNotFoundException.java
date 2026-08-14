package com.example.demo.exception;

public class IssueNotFoundException extends ResourceNotFoundException {

    public IssueNotFoundException(String message) {
        super(message);
    }
}
