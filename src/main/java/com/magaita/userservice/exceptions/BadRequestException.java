package com.magaita.userservice.exceptions;


public class BadRequestException extends RuntimeException{

    public BadRequestException(String ex){
        super(ex);
    }

}
