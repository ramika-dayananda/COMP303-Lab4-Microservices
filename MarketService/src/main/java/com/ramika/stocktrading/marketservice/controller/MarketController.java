package com.ramika.stocktrading.marketservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ramika.stocktrading.marketservice.dto.MarketOrderRequest;
import com.ramika.stocktrading.marketservice.entity.Market;
import com.ramika.stocktrading.marketservice.service.MarketService;

@RestController
@RequestMapping("/api/market")
public class MarketController {

    private final MarketService marketService;

    public MarketController(MarketService marketService) {
        this.marketService = marketService;
    }

    @PostMapping("/stocks")
    public ResponseEntity<Market> createStock(@RequestBody Market stock) {
        return ResponseEntity.ok(marketService.createStock(stock));
    }

    @GetMapping("/stocks")
    public ResponseEntity<List<Market>> getAllStocks() {
        return ResponseEntity.ok(marketService.getAllStocks());
    }

    @PostMapping("/place-order")
    public ResponseEntity<?> placeOrder(
            @RequestBody MarketOrderRequest request) {

        try {
            Market updatedStock = marketService.placeOrder(
                    request.getStockSymbol(),
                    request.getQuantity()
            );

            return ResponseEntity.ok(updatedStock);

        } catch (RuntimeException exception) {
            return ResponseEntity.badRequest()
                    .body(exception.getMessage());
        }
    }
}