package com.example.api_gateway;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;

@RestController
public class FallbackController {

    @RequestMapping("/product-fallback")
    public Mono<String> productFallback() {
        return Mono.just("Product Service is DOWN. This fallback is working!");
    }

    @RequestMapping("/department-fallback")
    public Mono<String> departmentFallback() {
        return Mono.just("Department Service is DOWN. This fallback is working!");
    }
}



//Case 1: Department Service is DOWN
//Flow:
//Client → localhost:8080/product/1
//API Gateway forwards → Product Service
//Product calls Department Service → FAIL
//CircuitBreaker in Product Service triggers
//Fallback inside ProductReadService returns:
//
//{
//  "id": 1,
//  "name": "Laptop",
//  "price": 55000,
//  "department": {
//    "id": 0,
//    "name": "Temporary Department – Service Down"
//  }
//}
//
//
//✔ User gets smooth response
//✔ No downtime
//✔ Teaching point: Resilience at service-to-service level
//
//🔴 Case 2: Product Service is DOWN
//
//Flow:
//
//Client → localhost:8080/product/1
//
//Product service is dead (8096 not responding)
//
//API Gateway CircuitBreaker opens
//
//Gateway fallback product-fallback is returned:
//
//"Product Service is down — served by API Gateway fallback!"
//
//
//✔ API Gateway protects the system
//✔ No “500 error”
//✔ Teaching point: Resilience at gateway level
//
//⭐ STEP 7 — Nice Teaching Diagram (Explain to Students)
//CLIENT
//  ↓
//API Gateway (CircuitBreaker Level 1)
//  ↓
//Product Service (CircuitBreaker Level 2)
//  ↓
//Department Service
//
//⭐ STEP 8 — What Students Learn Clearly
//✔ Microservice → Microservice call using Feign
//✔ Circuit Breaker inside service
//✔ API Gateway route-based Circuit Breaker
//✔ Fallback inside service
//✔ Fallback inside gateway
//✔ Proper failure handling
//✔ Zero-downtime system
//✔ Real-world architecture
