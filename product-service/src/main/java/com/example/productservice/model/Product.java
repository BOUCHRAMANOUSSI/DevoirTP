package com.example.productservice.model;

import javax.persistence.*;
import javax.validation.constraints.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    private String productId;

    @NotBlank(message = "Le nom est obligatoire")
    private String name;

    @Min(value = 0, message = "Le poids ne peut pas être négatif")
    @Max(value = 100, message = "Le poids ne peut pas dépasser 100kg")
    private double weight;

    public Product() {}

    public Product(String productId, String name, double weight) {
        this.productId = productId;
        this.name = name;
        this.weight = weight;
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
}
