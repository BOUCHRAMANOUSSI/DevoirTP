package com.example.productservice.dto;

import javax.validation.constraints.*;

public class ProductRequestDTO {

    @NotBlank(message = "Le nom est obligatoire")
    private String name;

    @Min(value = 0, message = "Le poids ne peut pas être négatif")
    @Max(value = 100, message = "Le poids ne peut pas dépasser 100kg")
    private double weight;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
}
