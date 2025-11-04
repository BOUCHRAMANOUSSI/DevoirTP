package com.example.recommendationservice.repository;

import com.example.recommendationservice.model.Recommendation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecommendationRepository extends JpaRepository<Recommendation, Long> {
    
    /**
     * Trouve toutes les recommandations pour un produit spécifique
     */
    List<Recommendation> findByProductId(Long productId);
    
    /**
     * Trouve une recommandation spécifique par son ID
     */
    Recommendation findByRecommendationId(Long recommendationId);
    
    /**
     * Vérifie si une recommandation existe pour un produit
     */
    boolean existsByProductIdAndRecommendationId(Long productId, Long recommendationId);
}