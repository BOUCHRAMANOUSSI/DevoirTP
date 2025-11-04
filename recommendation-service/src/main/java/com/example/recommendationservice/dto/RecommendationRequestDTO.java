package com.example.recommendationservice.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class RecommendationRequestDTO {
    
    @NotNull(message = "Product ID is required")
    private Long productId;
    
    @NotNull(message = "Recommendation ID is required")
    private Long recommendationId;
    
    @NotNull(message = "Author is required")
    private String author;
    
    @NotNull(message = "Rate is required")
    @Min(value = 0, message = "Rate must be between 0 and 100")
    @Max(value = 100, message = "Rate must be between 0 and 100")
    private Integer rate;
    
    private String content;
    
    // Constructeurs
    public RecommendationRequestDTO() {
    }
    
    public RecommendationRequestDTO(Long productId, Long recommendationId, String author, Integer rate, String content) {
        this.productId = productId;
        this.recommendationId = recommendationId;
        this.author = author;
        this.rate = rate;
        this.content = content;
    }
    
    // Getters et Setters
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
        return "RecommendationRequestDTO{" +
                "productId=" + productId +
                ", recommendationId=" + recommendationId +
                ", author='" + author + '\'' +
                ", rate=" + rate +
                ", content='" + content + '\'' +
                '}';
    }
}