package com.example.product_composite_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecommendationDTO {

    private Long recommendationId;

    private String author;
    private Integer rate;
    private String content;
    private Long productId;
}
