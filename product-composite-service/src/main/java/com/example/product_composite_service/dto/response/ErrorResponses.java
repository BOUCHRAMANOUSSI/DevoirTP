package com.example.product_composite_service.dto.response;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponses {
    
    private String message;
    private String path;
    private Date timestamp;
}