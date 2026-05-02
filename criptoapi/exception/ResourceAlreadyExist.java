package com.emir.criptoapi.exception;

public class ResourceAlreadyExist extends RuntimeException {
    public ResourceAlreadyExist(String message)
    {
        super(message);
    }
}
