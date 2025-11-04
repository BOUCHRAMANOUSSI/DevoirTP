// package com.example.product_composite_service.service;

// import java.util.ArrayList;
// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import com.example.product_composite_service.clients.ProductFeignClient;
// import com.example.product_composite_service.clients.RecommendationFeignClient;
// import com.example.product_composite_service.clients.ReviewFeignClient;
// import com.example.product_composite_service.dto.ProductDTO;
// import com.example.product_composite_service.dto.RecommendationDTO;
// import com.example.product_composite_service.dto.ReviewDTO;
// import com.example.product_composite_service.dto.request.ProductCompositeRequest;
// import com.example.product_composite_service.dto.response.ProductCompositeResponse;
// import com.example.product_composite_service.exception.ProductCompositeNotFoundException;

// @Service
// public class ProductCompositeService {

//     @Autowired
//     private ProductFeignClient productFeignClient;
//     @Autowired
//     private RecommendationFeignClient recommendationFeignClient;
//     @Autowired
//     private ReviewFeignClient reviewFeignClient;

//     public List<ProductCompositeResponse> getAll() {
//         // Since no DB, we need to fetch all products first. Assuming product-service has a getAll endpoint.
//         // But looking at FeignClient, it only has getProductById. We might need to assume or add a way to get all productIds.
//         // For simplicity, since getAll is not feasible without knowing all productIds, we can return an empty list or throw exception.
//         // Alternatively, if product-service has a getAll, but it's not in the client. For now, return empty list.
//         return new ArrayList<>();
//     }

//     public ProductCompositeResponse getById(Long id) {
//         // Treat id as productId
//         ProductDTO productDTO = null;
//         List<ReviewDTO> reviews = null;
//         List<RecommendationDTO> recommendations = null;

//         try {
//             productDTO = productFeignClient.getProductById(id);
//         } catch (Exception e) {
//             throw new ProductCompositeNotFoundException("Product not found with id: " + id);
//         }

//         try {
//             reviews = reviewFeignClient.getReviewsByProductId(id);
//         } catch (Exception e) {
//             reviews = new ArrayList<>();
//         }

//         try {
//             recommendations = recommendationFeignClient.getRecommendationsByProductId(id);
//         } catch (Exception e) {
//             recommendations = new ArrayList<>();
//         }

//         return new ProductCompositeResponse(
//                 id, // productCompositeId set to id (productId)
//                 id,
//                 productDTO,
//                 reviews,
//                 recommendations
//         );
//     }

//     public ProductCompositeResponse create(ProductCompositeRequest request) {
//         // Since no DB, construct response by fetching data from services based on request.productId (first one)
//         Long productId = null;
//         if (request.getProductId() != null && !request.getProductId().isEmpty()) {
//             productId = request.getProductId().get(0);
//         } else {
//             throw new IllegalArgumentException("ProductId is required");
//         }

//         ProductDTO productDTO = null;
//         List<ReviewDTO> reviews = null;
//         List<RecommendationDTO> recommendations = null;

//         try {
//             productDTO = productFeignClient.getProductById(productId);
//         } catch (Exception e) {
//             throw new ProductCompositeNotFoundException("Product not found with id: " + productId);
//         }

//         try {
//             reviews = reviewFeignClient.getReviewsByProductId(productId);
//         } catch (Exception e) {
//             reviews = new ArrayList<>();
//         }

//         try {
//             recommendations = recommendationFeignClient.getRecommendationsByProductId(productId);
//         } catch (Exception e) {
//             recommendations = new ArrayList<>();
//         }

//         return new ProductCompositeResponse(
//                 productId, // productCompositeId set to productId
//                 productId,
//                 productDTO,
//                 reviews,
//                 recommendations
//         );
//     }
// }

// ------------------------------------------------
package com.example.product_composite_service.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.product_composite_service.clients.ProductFeignClient;
import com.example.product_composite_service.clients.RecommendationFeignClient;
import com.example.product_composite_service.clients.ReviewFeignClient;
import com.example.product_composite_service.dto.ProductDTO;
import com.example.product_composite_service.dto.RecommendationDTO;
import com.example.product_composite_service.dto.ReviewDTO;
import com.example.product_composite_service.dto.request.ProductCompositeRequest;
import com.example.product_composite_service.dto.response.ProductCompositeResponse;
import com.example.product_composite_service.exception.ProductCompositeNotFoundException;

// 🔥 IMPORTATIONS POUR CIRCUIT BREAKER
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ProductCompositeService {

    private static final Logger logger = LoggerFactory.getLogger(ProductCompositeService.class);

    @Autowired
    private ProductFeignClient productFeignClient;
    @Autowired
    private RecommendationFeignClient recommendationFeignClient;
    @Autowired
    private ReviewFeignClient reviewFeignClient;

    public List<ProductCompositeResponse> getAll() {
        // Since no DB, we need to fetch all products first. Assuming product-service has a getAll endpoint.
        // But looking at FeignClient, it only has getProductById. We might need to assume or add a way to get all productIds.
        // For simplicity, since getAll is not feasible without knowing all productIds, we can return an empty list or throw exception.
        // Alternatively, if product-service has a getAll, but it's not in the client. For now, return empty list.
        return new ArrayList<>();
    }

    // AJOUT DU CIRCUIT BREAKER SUR LA MÉTHODE PRINCIPALE
    @CircuitBreaker(name = "productComposite", fallbackMethod = "getByIdFallback")
    @Retry(name = "productComposite")
    public ProductCompositeResponse getById(Long id) {
        logger.info("Tentative de récupération du produit composite ID: {}", id);
        
        // Treat id as productId
        ProductDTO productDTO = null;
        List<ReviewDTO> reviews = null;
        List<RecommendationDTO> recommendations = null;

        try {
            productDTO = productFeignClient.getProductById(id);
            logger.info("Produit récupéré avec succès: {}", productDTO.getName());
        } catch (Exception e) {
            logger.error("Erreur lors de la récupération du produit: {}", e.getMessage());
            throw new ProductCompositeNotFoundException("Product not found with id: " + id);
        }

        try {
            reviews = reviewFeignClient.getReviewsByProductId(id);
            logger.info("Avis récupérés: {} avis", reviews.size());
        } catch (Exception e) {
            logger.warn("Impossible de récupérer les avis: {}", e.getMessage());
            reviews = new ArrayList<>();
        }

        try {
            recommendations = recommendationFeignClient.getRecommendationsByProductId(id);
            logger.info("Recommandations récupérées: {} recommandations", recommendations.size());
        } catch (Exception e) {
            logger.warn("Impossible de récupérer les recommandations: {}", e.getMessage());
            recommendations = new ArrayList<>();
        }

        logger.info("Produit composite récupéré avec succès pour ID: {}", id);
        return new ProductCompositeResponse(
                id, // productCompositeId set to id (productId)
                id,
                productDTO,
                reviews,
                recommendations
        );
    }

    // MÉTHODE FALLBACK - Activée quand le Circuit Breaker est OPEN
    public ProductCompositeResponse getByIdFallback(Long id, Throwable throwable) {
        logger.warn("CIRCUIT BREAKER ACTIVÉ - Fallback pour le produit ID: {}, Erreur: {}", id, throwable.getMessage());
        
        // Création de données de fallback
        ProductDTO fallbackProduct = new ProductDTO();
        fallbackProduct.setProductId(id);
        fallbackProduct.setName("Service temporairement indisponible");
        fallbackProduct.setWeight(0.0);

        ReviewDTO fallbackReview = new ReviewDTO();
        fallbackReview.setProductId(id);
        fallbackReview.setAuthor("Système");
        fallbackReview.setSubject("Service en mode résilience");
        fallbackReview.setContent("Les services sont temporairement indisponibles. Veuillez réessayer dans quelques instants.");

        RecommendationDTO fallbackRecommendation = new RecommendationDTO();
        fallbackRecommendation.setRecommendationId(0L);
        fallbackRecommendation.setProductId(id);
        fallbackRecommendation.setAuthor("Système");
        fallbackRecommendation.setRate(0);
        fallbackRecommendation.setContent("Mode résilience activé - Recommandations temporairement indisponibles");

        List<ReviewDTO> fallbackReviews = Collections.singletonList(fallbackReview);
        List<RecommendationDTO> fallbackRecommendations = Collections.singletonList(fallbackRecommendation);

        logger.info("🛡 Retour des données de fallback pour ID: {}", id);
        return new ProductCompositeResponse(
                id,
                id,
                fallbackProduct,
                fallbackReviews,
                fallbackRecommendations
        );
    }

    // AJOUT DU CIRCUIT BREAKER SUR LA MÉTHODE CREATE AUSSI
    @CircuitBreaker(name = "productComposite", fallbackMethod = "createFallback")
    @Retry(name = "productComposite")
    public ProductCompositeResponse create(ProductCompositeRequest request) {
        logger.info("Tentative de création de produit composite");
        
        // Since no DB, construct response by fetching data from services based on request.productId (first one)
        Long productId = null;
        if (request.getProductId() != null && !request.getProductId().isEmpty()) {
            productId = request.getProductId().get(0);
        } else {
            throw new IllegalArgumentException("ProductId is required");
        }

        ProductDTO productDTO = null;
        List<ReviewDTO> reviews = null;
        List<RecommendationDTO> recommendations = null;

        try {
            productDTO = productFeignClient.getProductById(productId);
            logger.info("Produit récupéré pour création: {}", productDTO.getName());
        } catch (Exception e) {
            logger.error("Erreur lors de la récupération du produit pour création: {}", e.getMessage());
            throw new ProductCompositeNotFoundException("Product not found with id: " + productId);
        }

        try {
            reviews = reviewFeignClient.getReviewsByProductId(productId);
            logger.info("Avis récupérés pour création: {} avis", reviews.size());
        } catch (Exception e) {
            logger.warn("Impossible de récupérer les avis pour création: {}", e.getMessage());
            reviews = new ArrayList<>();
        }

        try {
            recommendations = recommendationFeignClient.getRecommendationsByProductId(productId);
            logger.info("Recommandations récupérées pour création: {} recommandations", recommendations.size());
        } catch (Exception e) {
            logger.warn("Impossible de récupérer les recommandations pour création: {}", e.getMessage());
            recommendations = new ArrayList<>();
        }

        logger.info("Produit composite créé avec succès pour ID: {}", productId);
        return new ProductCompositeResponse(
                productId, // productCompositeId set to productId
                productId,
                productDTO,
                reviews,
                recommendations
        );
    }

    // MÉTHODE FALLBACK POUR CREATE
    public ProductCompositeResponse createFallback(ProductCompositeRequest request, Throwable throwable) {
        logger.warn("CIRCUIT BREAKER ACTIVÉ - Fallback pour la création, Erreur: {}", throwable.getMessage());
        
        Long productId = request.getProductId() != null && !request.getProductId().isEmpty() 
            ? request.getProductId().get(0) 
            : 0L;

        // Création de données de fallback
        ProductDTO fallbackProduct = new ProductDTO();
        fallbackProduct.setProductId(productId);
        fallbackProduct.setName("Service temporairement indisponible - Mode création");
        fallbackProduct.setWeight(0.0);

        ReviewDTO fallbackReview = new ReviewDTO();
        fallbackReview.setProductId(productId);
        fallbackReview.setAuthor("Système");
        fallbackReview.setSubject("Création en mode résilience");
        fallbackReview.setContent("Les services de création sont temporairement indisponibles.");

        RecommendationDTO fallbackRecommendation = new RecommendationDTO();
        fallbackRecommendation.setRecommendationId(0L);
        fallbackRecommendation.setProductId(productId);
        fallbackRecommendation.setAuthor("Système");
        fallbackRecommendation.setRate(0);
        fallbackRecommendation.setContent("Mode résilience - Création temporairement indisponible");

        List<ReviewDTO> fallbackReviews = Collections.singletonList(fallbackReview);
        List<RecommendationDTO> fallbackRecommendations = Collections.singletonList(fallbackRecommendation);

        logger.info("Retour des données de fallback pour la création, Product ID: {}", productId);
        return new ProductCompositeResponse(
                productId,
                productId,
                fallbackProduct,
                fallbackReviews,
                fallbackRecommendations
        );
    }

    // MÉTHODE POUR TESTER LE CIRCUIT BREAKER (OPTIONNEL)
    @CircuitBreaker(name = "productComposite", fallbackMethod = "getByIdFallback")
    public ProductCompositeResponse testCircuitBreaker(Long id, boolean simulateError) {
        logger.info("Test du Circuit Breaker pour ID: {}, Simuler erreur: {}", id, simulateError);
        
        if (simulateError) {
            logger.warn("Simulation d'erreur forcée pour tester le Circuit Breaker");
            throw new RuntimeException("Erreur simulée pour tester la résilience");
        }
        
        return getById(id);
    }
}