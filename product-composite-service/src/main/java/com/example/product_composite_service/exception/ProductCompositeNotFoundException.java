package com.example.product_composite_service.exception;

import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ProductCompositeNotFoundException extends RuntimeException {

    public ProductCompositeNotFoundException(Long id){
        super("ProductComposite Not Found for id "+ id);
    }

    public ProductCompositeNotFoundException(String message) {
        super(message);
    }
}