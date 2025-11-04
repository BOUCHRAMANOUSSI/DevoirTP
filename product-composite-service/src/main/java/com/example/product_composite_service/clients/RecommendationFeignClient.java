package com.example.product_composite_service.clients;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.product_composite_service.dto.RecommendationDTO;

@FeignClient(name = "recommendation-service")
public interface RecommendationFeignClient {

    @GetMapping("/api/recommendations/product/{productId}")
    List<RecommendationDTO> getRecommendationsByProductId(@PathVariable Long productId);
}
