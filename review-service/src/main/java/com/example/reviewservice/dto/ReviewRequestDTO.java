package com.example.reviewservice.dto;

import jakarta.validation.constraints.NotBlank;

public class ReviewRequestDTO {
    private Long productId;

    @NotBlank(message = "Author is mandatory")
    private String author;

    @NotBlank(message = "Subject is mandatory")
    private String subject;

    @NotBlank(message = "Content is mandatory")
    private String content;

    // Constructors
    public ReviewRequestDTO() {}

    public ReviewRequestDTO(Long productId, String author, String subject, String content) {
        this.productId = productId;
        this.author = author;
        this.subject = subject;
        this.content = content;
    }

    // Getters and Setters
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}