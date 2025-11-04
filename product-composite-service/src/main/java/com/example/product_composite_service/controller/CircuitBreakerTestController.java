package com.example.product_composite_service.controller;

import com.example.product_composite_service.dto.request.ProductCompositeRequest;
import com.example.product_composite_service.dto.response.ProductCompositeResponse;
import com.example.product_composite_service.service.ProductCompositeService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/product-composite/test")
public class CircuitBreakerTestController {

    private static final Logger logger = LoggerFactory.getLogger(CircuitBreakerTestController.class);

    @Autowired
    private ProductCompositeService productCompositeService;

    // 🔥 ENDPOINT POUR TESTER LE CIRCUIT BREAKER - GET BY ID
    @CircuitBreaker(name = "productCompositeController", fallbackMethod = "getByIdFallback")
    @Retry(name = "productCompositeController")
    @GetMapping("/resilience/{id}")
    public ResponseEntity<ProductCompositeResponse> getByIdWithResilience(@PathVariable Long id) {
        logger.info("🔗 Controller - Tentative de récupération résiliente ID: {}", id);
        try {
            ProductCompositeResponse response = productCompositeService.getById(id);
            logger.info("✅ Controller - Récupération réussie ID: {}", id);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("❌ Controller - Erreur lors de la récupération ID: {}", id, e);
            return ResponseEntity.status(503).build();
        }
    }

    // 🔥 MÉTHODE FALLBACK POUR GET BY ID
    public ResponseEntity<ProductCompositeResponse> getByIdFallback(Long id, Throwable throwable) {
        logger.warn("🔄 CONTROLLER FALLBACK - Circuit Breaker activé pour ID: {}, Erreur: {}", id, throwable.getMessage());
        
        // Retourner une réponse de fallback au niveau du controller
        return ResponseEntity.ok(createFallbackResponse(id, "Mode résilience - Service temporairement indisponible"));
    }

    // 🔥 ENDPOINT POUR TESTER LE CIRCUIT BREAKER - CREATE
    @CircuitBreaker(name = "productCompositeController", fallbackMethod = "createFallback")
    @Retry(name = "productCompositeController")
    @PostMapping("/resilience")
    public ResponseEntity<ProductCompositeResponse> createWithResilience(@RequestBody ProductCompositeRequest request) {
        logger.info("🔗 Controller - Tentative de création résiliente");
        try {
            ProductCompositeResponse response = productCompositeService.create(request);
            logger.info("✅ Controller - Création réussie");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("❌ Controller - Erreur lors de la création", e);
            return ResponseEntity.status(503).build();
        }
    }

    // 🔥 MÉTHODE FALLBACK POUR CREATE
    public ResponseEntity<ProductCompositeResponse> createFallback(ProductCompositeRequest request, Throwable throwable) {
        logger.warn("🔄 CONTROLLER FALLBACK - Circuit Breaker activé pour création, Erreur: {}", throwable.getMessage());
        
        Long productId = request.getProductId() != null && !request.getProductId().isEmpty() 
            ? request.getProductId().get(0) 
            : 0L;
            
        return ResponseEntity.ok(createFallbackResponse(productId, "Mode résilience - Création temporairement indisponible"));
    }

    // 🔥 MÉTHODE POUR SIMULER DES ERREURS (TEST MANUEL)
    @CircuitBreaker(name = "productCompositeController", fallbackMethod = "simulateErrorFallback")
    @GetMapping("/simulate-error/{id}")
    public ResponseEntity<ProductCompositeResponse> simulateError(@PathVariable Long id, 
                                                                  @RequestParam(defaultValue = "false") boolean forceError) {
        logger.info("🧪 Controller - Test de simulation d'erreur ID: {}, ForceError: {}", id, forceError);
        
        if (forceError) {
            logger.warn("🧨 Controller - Simulation d'erreur forcée");
            throw new RuntimeException("Erreur simulée depuis le controller pour tester la résilience");
        }
        
        try {
            ProductCompositeResponse response = productCompositeService.getById(id);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de l'appel au service", e);
        }
    }

    // 🔥 FALLBACK POUR SIMULATION D'ERREUR
    public ResponseEntity<ProductCompositeResponse> simulateErrorFallback(Long id, boolean forceError, Throwable throwable) {
        logger.warn("🔄 CONTROLLER FALLBACK - Simulation d'erreur, ID: {}, Erreur: {}", id, throwable.getMessage());
        return ResponseEntity.ok(createFallbackResponse(id, "Fallback activé - Test de résilience réussi"));
    }

    // 🔥 ENDPOINT POUR TESTER LA RÉSILIENCE AVEC DIFFÉRENTS SCÉNARIOS
    @CircuitBreaker(name = "productCompositeController", fallbackMethod = "scenarioTestFallback")
    @GetMapping("/scenario/{id}")
    public ResponseEntity<ProductCompositeResponse> testResilienceScenario(
            @PathVariable Long id,
            @RequestParam(defaultValue = "normal") String scenario) {
        
        logger.info("🎯 Controller - Test de scénario de résilience ID: {}, Scenario: {}", id, scenario);
        
        switch (scenario.toLowerCase()) {
            case "timeout":
                logger.warn("⏰ Simulation de timeout");
                // Simuler un long processing
                try { Thread.sleep(5000); } catch (InterruptedException e) { }
                break;
            case "error":
                logger.warn("💥 Simulation d'erreur");
                throw new RuntimeException("Scénario d'erreur simulé");
            case "normal":
            default:
                // Comportement normal
                break;
        }
        
        try {
            ProductCompositeResponse response = productCompositeService.getById(id);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors du scénario: " + scenario, e);
        }
    }

    // 🔥 FALLBACK POUR SCÉNARIOS DE TEST
    public ResponseEntity<ProductCompositeResponse> scenarioTestFallback(Long id, String scenario, Throwable throwable) {
        logger.warn("🔄 CONTROLLER FALLBACK - Scénario: {}, ID: {}, Erreur: {}", scenario, id, throwable.getMessage());
        
        String message = "Fallback - Scénario: " + scenario;
        return ResponseEntity.ok(createFallbackResponse(id, message));
    }

    // 🔥 MÉTHODE UTILITAIRE POUR CRÉER UNE RÉPONSE DE FALLBACK
    private ProductCompositeResponse createFallbackResponse(Long productId, String message) {
        // Vous devrez adapter cette méthode selon vos DTOs existants
        // Pour l'instant, je retourne null car je ne connais pas la structure exacte de vos DTOs
        // Mais en pratique, vous créeriez un ProductCompositeResponse avec des données de fallback
        
        logger.info("🛡 Controller - Création de réponse fallback pour ID: {}", productId);
        
        // Retourner null pour l'instant - À adapter selon vos DTOs
        return null;
        
        /* 
        // EXEMPLE SI VOUS AVEZ ACCÈS AUX DTOS :
        ProductDTO fallbackProduct = new ProductDTO();
        fallbackProduct.setProductId(productId);
        fallbackProduct.setName(message);
        fallbackProduct.setWeight(0.0);

        return new ProductCompositeResponse(
            productId,
            productId,
            fallbackProduct,
            new ArrayList<>(),
            new ArrayList<>()
        );
        */
    }

    // 🔥 ENDPOINT POUR VÉRIFIER LE STATUT DU CIRCUIT BREAKER
    @GetMapping("/circuit-breaker-status")
    public ResponseEntity<String> getCircuitBreakerStatus() {
        return ResponseEntity.ok("""
            🛡 Circuit Breaker Controller - Statut
            =================================
            ✅ Endpoints de test actifs:
            - GET  /api/product-composite/test/resilience/{id}
            - POST /api/product-composite/test/resilience
            - GET  /api/product-composite/test/simulate-error/{id}?forceError=true
            - GET  /api/product-composite/test/scenario/{id}?scenario=timeout|error|normal
            
            📊 Métriques: /actuator/circuitbreakers
            """);
    }
}