package com.archflow.identity.service;

public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException() {
        super("A user with the email already exists.");
    }
    
}
