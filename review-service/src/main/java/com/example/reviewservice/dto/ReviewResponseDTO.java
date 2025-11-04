package com.example.reviewservice.dto;

public class ReviewResponseDTO {
    private Long id;
    private Long productId;
    private String author;
    private String subject;
    private String content;

    // Constructors
    public ReviewResponseDTO() {}

    public ReviewResponseDTO(Long id, Long productId, String author, String subject, String content) {
        this.id = id;
        this.productId = productId;
        this.author = author;
        this.subject = subject;
        this.content = content;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}