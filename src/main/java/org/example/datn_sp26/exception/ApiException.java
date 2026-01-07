package org.example.datn_sp26.exception;

public class ApiException extends RuntimeException{
    public final String ma;
    public String getCode(){
        return ma;
    }

    public ApiException(String message, String ma) {
        super(message);
        this.ma = ma;
    }
}
