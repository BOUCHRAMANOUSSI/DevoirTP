package com.example.reviewservice.controller;

import com.example.reviewservice.dto.ReviewRequestDTO;
import com.example.reviewservice.dto.ReviewResponseDTO;
import com.example.reviewservice.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<ReviewResponseDTO>> getReviewsByProductId(@PathVariable Long productId) {
        List<ReviewResponseDTO> reviews = reviewService.getReviewsByProductId(productId);
        return ResponseEntity.ok(reviews);
    }

    @PostMapping
    public ResponseEntity<ReviewResponseDTO> createReview(@RequestBody ReviewRequestDTO reviewRequest) {
        ReviewResponseDTO createdReview = reviewService.createReview(reviewRequest);
        return ResponseEntity.ok(createdReview);
    }

    @DeleteMapping("/product/{productId}")
    public ResponseEntity<Void> deleteReviewsByProductId(@PathVariable Long productId) {
        reviewService.deleteReviewsByProductId(productId);
        return ResponseEntity.ok().build();
    }
}