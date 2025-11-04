package com.example.product_composite_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;

import com.example.product_composite_service.dto.response.ErrorResponses;
import com.example.product_composite_service.exception.ErrorException;
import com.example.product_composite_service.exception.ProductCompositeNotFoundException;

@RestController
@ControllerAdvice
public class ErrorController {

    @ExceptionHandler(ProductCompositeNotFoundException.class)
    public ResponseEntity<ErrorResponses> handleHotelNotFoundException(ProductCompositeNotFoundException ex, WebRequest request) {
        String path = request.getDescription(true).replace("uri", "");
        ErrorResponses errorResponse = new ErrorResponses(ex.getMessage(), path, new java.util.Date());
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ErrorException.class)
    public ResponseEntity<ErrorResponses> handleErrorException(ErrorException ex, WebRequest request) {
        String path = request.getDescription(true).replace("uri", "");
        ErrorResponses errorResponse = new ErrorResponses(ex.getMessage(), path, new java.util.Date());
        return new ResponseEntity<>(errorResponse, ex.getHttpStatus());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponses> handleGenericException(Exception ex, WebRequest request) {
        String path = request.getDescription(true).replace("uri", "");
        ErrorResponses errorResponse = new ErrorResponses(ex.getMessage(), path, new java.util.Date());
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
