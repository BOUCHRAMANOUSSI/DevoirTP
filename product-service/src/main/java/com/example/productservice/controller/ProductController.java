package com.example.productservice.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import com.example.productservice.service.ProductService;
import com.example.productservice.dto.*;

@RestController
@RequestMapping("/api/products")
@Validated
public class ProductController {

    private final ProductService svc;

    public ProductController(ProductService svc) {
        this.svc = svc;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponseDTO create(@RequestBody @Validated ProductRequestDTO dto) {
        return svc.create(dto);
    }

    @GetMapping("/{id}")
    public ProductResponseDTO getById(@PathVariable String id) {
        return svc.getById(id);
    }

    @GetMapping
    public List<ProductResponseDTO> all() {
        return svc.findAll();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        svc.delete(id);
    }
}
