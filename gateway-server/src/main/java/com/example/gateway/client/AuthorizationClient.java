package com.example.gatewayserver.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import reactor.core.publisher.Mono;

@FeignClient(name = "authorization-service")
public interface AuthorizationClient {
    
    @PostMapping("/auth/validate")
    Mono<Boolean> validateUser(
        @RequestParam String username,
        @RequestParam String password,
        @RequestParam String role);
}