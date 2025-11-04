package com.example.product_composite_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.product_composite_service.dto.request.ProductCompositeRequest;
import com.example.product_composite_service.dto.response.ProductCompositeResponse;
import com.example.product_composite_service.service.ProductCompositeService;

@RestController
@RequestMapping("/api/product-composite")
public class ProductCompositeController {

    @Autowired
    private ProductCompositeService productCompositeService;

    @GetMapping
    public List<ProductCompositeResponse> getAll() {
        return productCompositeService.getAll();
    }

    @GetMapping("/{id}")
    public ProductCompositeResponse getById(@PathVariable Long id) {
        return productCompositeService.getById(id);
    }

    @PostMapping
    public ProductCompositeResponse create(@RequestBody ProductCompositeRequest request) {
        return productCompositeService.create(request);
    }

}
