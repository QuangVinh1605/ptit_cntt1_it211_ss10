package org.example.ex_04.exception;

public class BusinessException
        extends RuntimeException{

    public BusinessException(
            String message
    ){

        super(message);

    }

}