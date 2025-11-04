package com.example.recommendationservice.controller;

import com.example.recommendationservice.dto.RecommendationRequestDTO;
import com.example.recommendationservice.dto.RecommendationResponseDTO;
import com.example.recommendationservice.service.RecommendationService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {
    
    private static final Logger log = LoggerFactory.getLogger(RecommendationController.class);
    
    private final RecommendationService recommendationService;
    
    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }
    
    /**
     * Créer une nouvelle recommandation
     * POST /api/recommendations
     */
    @PostMapping
    public ResponseEntity<RecommendationResponseDTO> createRecommendation(
            @Valid @RequestBody RecommendationRequestDTO requestDTO) {
        log.info("REST request to create recommendation");
        RecommendationResponseDTO response = recommendationService.createRecommendation(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    /**
     * Récupérer toutes les recommandations
     * GET /api/recommendations
     */
    @GetMapping
    public ResponseEntity<List<RecommendationResponseDTO>> getAllRecommendations() {
        log.info("REST request to get all recommendations");
        List<RecommendationResponseDTO> recommendations = recommendationService.getAllRecommendations();
        return ResponseEntity.ok(recommendations);
    }
    
    /**
     * Récupérer une recommandation par ID
     * GET /api/recommendations/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<RecommendationResponseDTO> getRecommendationById(@PathVariable Long id) {
        log.info("REST request to get recommendation with ID: {}", id);
        RecommendationResponseDTO recommendation = recommendationService.getRecommendationById(id);
        return ResponseEntity.ok(recommendation);
    }
    
    /**
     * Récupérer toutes les recommandations pour un produit
     * GET /api/recommendations/product/{productId}
     */
    @GetMapping("/product/{productId}")
    public ResponseEntity<List<RecommendationResponseDTO>> getRecommendationsByProductId(
            @PathVariable Long productId) {
        log.info("REST request to get recommendations for product: {}", productId);
        List<RecommendationResponseDTO> recommendations = 
                recommendationService.getRecommendationsByProductId(productId);
        return ResponseEntity.ok(recommendations);
    }
    
    /**
     * Mettre à jour une recommandation
     * PUT /api/recommendations/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<RecommendationResponseDTO> updateRecommendation(
            @PathVariable Long id,
            @Valid @RequestBody RecommendationRequestDTO requestDTO) {
        log.info("REST request to update recommendation with ID: {}", id);
        RecommendationResponseDTO response = recommendationService.updateRecommendation(id, requestDTO);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Supprimer une recommandation
     * DELETE /api/recommendations/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecommendation(@PathVariable Long id) {
        log.info("REST request to delete recommendation with ID: {}", id);
        recommendationService.deleteRecommendation(id);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Health check endpoint
     * GET /api/recommendations/health
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Recommendation Service is UP and running!");
    }
}