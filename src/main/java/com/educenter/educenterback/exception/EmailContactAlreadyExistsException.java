package com.educenter.educenterback.exception;

public class EmailContactAlreadyExistsException extends RuntimeException {
    public EmailContactAlreadyExistsException(String message) {
        super(message);
    }
}
