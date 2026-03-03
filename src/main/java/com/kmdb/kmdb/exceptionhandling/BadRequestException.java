package com.kmdb.kmdb.exceptionhandling;

public class BadRequestException extends RuntimeException {

    //400 CUSTOM EXCEPTION
    public BadRequestException(String message) {
        super(message);
    }

}
