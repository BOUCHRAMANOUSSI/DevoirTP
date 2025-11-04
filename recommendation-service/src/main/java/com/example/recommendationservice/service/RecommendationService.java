package com.example.recommendationservice.service;

import com.example.recommendationservice.dto.RecommendationRequestDTO;
import com.example.recommendationservice.dto.RecommendationResponseDTO;
import com.example.recommendationservice.exception.NotFoundException;
import com.example.recommendationservice.model.Recommendation;
import com.example.recommendationservice.repository.RecommendationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class RecommendationService {
    
    private static final Logger log = LoggerFactory.getLogger(RecommendationService.class);
    
    private final RecommendationRepository recommendationRepository;
    
    public RecommendationService(RecommendationRepository recommendationRepository) {
        this.recommendationRepository = recommendationRepository;
    }
    
    /**
     * Créer une nouvelle recommandation
     */
    public RecommendationResponseDTO createRecommendation(RecommendationRequestDTO requestDTO) {
        log.info("Creating recommendation for product: {}", requestDTO.getProductId());
        
        Recommendation recommendation = new Recommendation();
        recommendation.setProductId(requestDTO.getProductId());
        recommendation.setRecommendationId(requestDTO.getRecommendationId());
        recommendation.setAuthor(requestDTO.getAuthor());
        recommendation.setRate(requestDTO.getRate());
        recommendation.setContent(requestDTO.getContent());
        
        Recommendation saved = recommendationRepository.save(recommendation);
        log.info("Recommendation created with ID: {}", saved.getId());
        
        return mapToResponseDTO(saved);
    }
    
    /**
     * Récupérer toutes les recommandations
     */
    @Transactional(readOnly = true)
    public List<RecommendationResponseDTO> getAllRecommendations() {
        log.info("Fetching all recommendations");
        return recommendationRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Récupérer une recommandation par ID
     */
    @Transactional(readOnly = true)
    public RecommendationResponseDTO getRecommendationById(Long id) {
        log.info("Fetching recommendation with ID: {}", id);
        Recommendation recommendation = recommendationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Recommendation not found with ID: " + id));
        return mapToResponseDTO(recommendation);
    }
    
    /**
     * Récupérer toutes les recommandations pour un produit
     */
    @Transactional(readOnly = true)
    public List<RecommendationResponseDTO> getRecommendationsByProductId(Long productId) {
        log.info("Fetching recommendations for product: {}", productId);
        return recommendationRepository.findByProductId(productId)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Mettre à jour une recommandation
     */
    public RecommendationResponseDTO updateRecommendation(Long id, RecommendationRequestDTO requestDTO) {
        log.info("Updating recommendation with ID: {}", id);
        
        Recommendation recommendation = recommendationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Recommendation not found with ID: " + id));
        
        recommendation.setProductId(requestDTO.getProductId());
        recommendation.setRecommendationId(requestDTO.getRecommendationId());
        recommendation.setAuthor(requestDTO.getAuthor());
        recommendation.setRate(requestDTO.getRate());
        recommendation.setContent(requestDTO.getContent());
        
        Recommendation updated = recommendationRepository.save(recommendation);
        log.info("Recommendation updated successfully");
        
        return mapToResponseDTO(updated);
    }
    
    /**
     * Supprimer une recommandation
     */
    public void deleteRecommendation(Long id) {
        log.info("Deleting recommendation with ID: {}", id);
        
        if (!recommendationRepository.existsById(id)) {
            throw new NotFoundException("Recommendation not found with ID: " + id);
        }
        
        recommendationRepository.deleteById(id);
        log.info("Recommendation deleted successfully");
    }
    
    /**
     * Mapper l'entité vers DTO de réponse
     */
    private RecommendationResponseDTO mapToResponseDTO(Recommendation recommendation) {
        return new RecommendationResponseDTO(
                recommendation.getId(),
                recommendation.getProductId(),
                recommendation.getRecommendationId(),
                recommendation.getAuthor(),
                recommendation.getRate(),
                recommendation.getContent()
        );
    }
}