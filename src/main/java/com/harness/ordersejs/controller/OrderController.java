package com.harness.ordersejs.controller;

import com.harness.ordersejs.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/api/orders")
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public Mono<String> createOrder() {
        long start = System.currentTimeMillis();
        orderService.createOrder();
        long latency = System.currentTimeMillis() - start;
        return Mono.just("Order created in " + latency + " ms");
    }
}
