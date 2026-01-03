package com.project.order.controller;

import java.util.List;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class OrderService {
    
    RestClient restClient;

    public OrderService(RestClient restClient) {
        this.restClient = restClient;
    }
    
    @CircuitBreaker(name = "order-circuit", fallbackMethod = "orderFailureFallback")
    public List<String> orderProductFromCart() {
        return restClient.get().uri("http://localhost:8080/products").
                                    retrieve().body(new ParameterizedTypeReference<List<String>>() {});
    }

    public List<String> orderFailureFallback(Throwable ex) {
        return List.of("Fallback product – service unavailable");
    }

}
