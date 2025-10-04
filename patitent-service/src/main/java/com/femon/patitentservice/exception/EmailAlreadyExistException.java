package com.femon.patitentservice.exception;

public class EmailAlreadyExistException extends RuntimeException {
    public EmailAlreadyExistException(String emailAlreadyExists) {
        super(emailAlreadyExists);
    }
}
