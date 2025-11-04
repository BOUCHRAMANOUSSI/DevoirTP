package com.example.product_composite_service.clients;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.product_composite_service.dto.ReviewDTO;

@FeignClient(name = "review-service")
public interface ReviewFeignClient {

    @GetMapping("/api/reviews/product/{productId}")
    List<ReviewDTO> getReviewsByProductId(@PathVariable Long productId);
}
