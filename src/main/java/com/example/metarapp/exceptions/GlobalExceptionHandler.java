package com.example.metarapp.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {
    // Map your custom exception to 404 Not Found
    @ExceptionHandler(AirportAlreadyExistsException.class)
    public ResponseEntity<ErrorDetails> handleBadRequest(AirportAlreadyExistsException ex) {
        ErrorDetails error = new ErrorDetails(LocalDateTime.now(), ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // Map validation/logic errors to 400 Bad Request
    @ExceptionHandler(NoSuchAirportExistsException.class)
    public ResponseEntity<ErrorDetails> handleNotFound(NoSuchAirportExistsException ex) {
        return new ResponseEntity<>(new ErrorDetails(LocalDateTime.now(), ex.getMessage()), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleGlobalException(Exception ex, WebRequest request) {

        ErrorDetails error = new ErrorDetails(
                LocalDateTime.now(),
                ex.getMessage()
        );

        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
