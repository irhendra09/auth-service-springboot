package com.hendra.authservicespringboot.exception;

public class EmailAlreadyExistsException  extends RuntimeException{
    public EmailAlreadyExistsException(String message){
        super(message);
    }
}
