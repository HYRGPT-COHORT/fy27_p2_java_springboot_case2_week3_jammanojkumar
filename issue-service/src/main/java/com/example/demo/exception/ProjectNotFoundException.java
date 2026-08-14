package com.example.demo.exception;

public class ProjectNotFoundException
        extends ResourceNotFoundException {

    public ProjectNotFoundException(String message) {
        super(message);
    }
}