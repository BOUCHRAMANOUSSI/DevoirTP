package com.example.product_composite_service.dto.request;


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
public class ProductCompositeRequest {

    private List<Long> productId;
    private ProductDTO productDTO;

    private List<ReviewDTO> reviewDTOs;

    private List<RecommendationDTO> recommendationDTOs;
}
