package com.example.recommendationservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "recommendations")
public class Recommendation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "Product ID is required")
    @Column(name = "product_id", nullable = false)
    private Long productId;
    
    @NotNull(message = "Recommendation ID is required")
    @Column(name = "recommendation_id", nullable = false)
    private Long recommendationId;
    
    @NotNull(message = "Author is required")
    @Column(nullable = false)
    private String author;
    
    @NotNull(message = "Rate is required")
    @Min(value = 0, message = "Rate must be between 0 and 100")
    @Max(value = 100, message = "Rate must be between 0 and 100")
    @Column(nullable = false)
    private Integer rate;
    
    @Column(columnDefinition = "TEXT")
    private String content;
    
    // Constructeurs
    public Recommendation() {
    }
    
    public Recommendation(Long id, Long productId, Long recommendationId, String author, Integer rate, String content) {
        this.id = id;
        this.productId = productId;
        this.recommendationId = recommendationId;
        this.author = author;
        this.rate = rate;
        this.content = content;
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getProductId() {
        return productId;
    }
    
    public void setProductId(Long productId) {
        this.productId = productId;
    }
    
    public Long getRecommendationId() {
        return recommendationId;
    }
    
    public void setRecommendationId(Long recommendationId) {
        this.recommendationId = recommendationId;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public Integer getRate() {
        return rate;
    }
    
    public void setRate(Integer rate) {
        this.rate = rate;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    @Override
    public String toString() {
        return "Recommendation{" +
                "id=" + id +
                ", productId=" + productId +
                ", recommendationId=" + recommendationId +
                ", author='" + author + '\'' +
                ", rate=" + rate +
                ", content='" + content + '\'' +
                '}';
    }
}