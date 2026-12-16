package com.example.spring_learning.exception;

public class ServiceRequestNotFoundException extends RuntimeException {
    
    public ServiceRequestNotFoundException(String message){
        super(message);
    }
}
