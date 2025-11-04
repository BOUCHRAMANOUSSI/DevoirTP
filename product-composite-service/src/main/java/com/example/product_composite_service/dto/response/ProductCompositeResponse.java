package com.example.product_composite_service.dto.response;

import java.util.List;

import com.example.product_composite_service.dto.ProductDTO;
import com.example.product_composite_service.dto.RecommendationDTO;
import com.example.product_composite_service.dto.ReviewDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductCompositeResponse {

    private Long productCompositeId;

    private Long productId;
    private ProductDTO productDTO;

    private List<ReviewDTO> reviewDTOs;

    private List<RecommendationDTO> recommendationDTOs;
}
