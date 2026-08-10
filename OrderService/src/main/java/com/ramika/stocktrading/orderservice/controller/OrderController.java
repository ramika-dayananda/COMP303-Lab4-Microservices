package com.ramika.stocktrading.orderservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ramika.stocktrading.orderservice.dto.CreateOrderRequest;
import com.ramika.stocktrading.orderservice.entity.StockOrder;
import com.ramika.stocktrading.orderservice.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<?> createOrder(
            @RequestBody CreateOrderRequest request) {

        try {
            StockOrder savedOrder = orderService.createOrder(request);
            return ResponseEntity.ok(savedOrder);

        } catch (RuntimeException exception) {
            return ResponseEntity.badRequest()
                    .body(exception.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<StockOrder>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }
}