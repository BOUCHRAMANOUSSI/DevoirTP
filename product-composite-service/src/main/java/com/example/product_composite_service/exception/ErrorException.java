package com.example.product_composite_service.exception;

import org.springframework.http.HttpStatus;

import lombok.Data;

@Data
public class ErrorException extends RuntimeException {

    private HttpStatus httpStatus;
    private String message;
    private String detaile;

    public ErrorException(HttpStatus httpStatus, String message, String detaile) {
        super(message);
        this.httpStatus = httpStatus;
        this.message = message;
        this.detaile = detaile;
    }

}
