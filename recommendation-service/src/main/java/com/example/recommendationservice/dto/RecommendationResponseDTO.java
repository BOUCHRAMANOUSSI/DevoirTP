package com.example.recommendationservice.dto;

public class RecommendationResponseDTO {
    
    private Long id;
    private Long productId;
    private Long recommendationId;
    private String author;
    private Integer rate;
    private String content;
    
    // Constructeurs
    public RecommendationResponseDTO() {
    }
    
    public RecommendationResponseDTO(Long id, Long productId, Long recommendationId, String author, Integer rate, String content) {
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
        return "RecommendationResponseDTO{" +
                "id=" + id +
                ", productId=" + productId +
                ", recommendationId=" + recommendationId +
                ", author='" + author + '\'' +
                ", rate=" + rate +
                ", content='" + content + '\'' +
                '}';
    }
}