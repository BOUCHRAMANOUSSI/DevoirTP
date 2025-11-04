package com.example.reviewservice.service;

import com.example.reviewservice.model.Review;
import com.example.reviewservice.dto.ReviewRequestDTO;
import com.example.reviewservice.dto.ReviewResponseDTO;
import com.example.reviewservice.repository.ReviewRepository;
import com.example.reviewservice.exception.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    public List<ReviewResponseDTO> getReviewsByProductId(Long productId) {
        List<Review> reviews = reviewRepository.findByProductId(productId);
        if (reviews.isEmpty()) {
            throw new NotFoundException("No reviews found for product id: " + productId);
        }
        return reviews.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public ReviewResponseDTO createReview(ReviewRequestDTO reviewRequest) {
        Review review = new Review();
        review.setProductId(reviewRequest.getProductId());
        review.setAuthor(reviewRequest.getAuthor());
        review.setSubject(reviewRequest.getSubject());
        review.setContent(reviewRequest.getContent());

        Review savedReview = reviewRepository.save(review);
        return mapToDTO(savedReview);
    }

    public void deleteReviewsByProductId(Long productId) {
        reviewRepository.deleteByProductId(productId);
    }

    private ReviewResponseDTO mapToDTO(Review review) {
        return new ReviewResponseDTO(
                review.getId(),
                review.getProductId(),
                review.getAuthor(),
                review.getSubject(),
                review.getContent()
        );
    }
}