package com.example.metarapp.exceptions;

public class AirportAlreadyExistsException extends RuntimeException {
    private String message;

    public AirportAlreadyExistsException() {}

    public AirportAlreadyExistsException(String msg) {
        super(msg);
        this.message = msg;
    }
}
