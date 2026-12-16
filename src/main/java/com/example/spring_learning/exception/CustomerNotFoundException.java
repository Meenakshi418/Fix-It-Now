package com.example.spring_learning.exception;

public class CustomerNotFoundException extends RuntimeException {
    
    public CustomerNotFoundException(String message){
        super(message);
    }
}
