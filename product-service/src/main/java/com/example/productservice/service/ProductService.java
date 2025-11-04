package com.example.productservice.service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.example.productservice.dto.*;
import com.example.productservice.model.Product;
import com.example.productservice.repository.ProductRepository;
import com.example.productservice.exception.NotFoundException;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    private Product toEntity(ProductRequestDTO dto) {
        Product p = new Product();
        p.setProductId(UUID.randomUUID().toString());
        p.setName(dto.getName());
        p.setWeight(dto.getWeight());
        return p;
    }

    private ProductResponseDTO toResponse(Product p) {
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setProductId(p.getProductId());
        dto.setName(p.getName());
        dto.setWeight(p.getWeight());
        return dto;
    }

    public ProductResponseDTO create(ProductRequestDTO dto) {
        Product saved = repo.save(toEntity(dto));
        return toResponse(saved);
    }

    public ProductResponseDTO getById(String id) {
        Product p = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Produit introuvable : " + id));
        return toResponse(p);
    }

    public List<ProductResponseDTO> findAll() {
        return repo.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public void delete(String id) {
        repo.deleteById(id);
    }
}
