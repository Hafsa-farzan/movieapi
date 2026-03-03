package com.kmdb.kmdb.exceptionhandling;

public class ResourceNotFoundException extends RuntimeException {

    //404 CUSTOM EXCEPTION
    public ResourceNotFoundException(String message) {
        super(message);
    }
    
}
