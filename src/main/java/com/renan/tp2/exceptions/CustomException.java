package com.renan.tp2.exceptions;

import org.springframework.http.HttpStatus;

public abstract class CustomException extends Exception{
    protected HttpStatus statusCode;
    protected String message;

    public HttpStatus getStatusCode(){
        return statusCode;
    }

    public String getMessage(){
        return message;
    }
}
