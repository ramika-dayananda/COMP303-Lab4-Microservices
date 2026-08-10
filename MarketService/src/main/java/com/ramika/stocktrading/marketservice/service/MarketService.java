package com.ramika.stocktrading.marketservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ramika.stocktrading.marketservice.entity.Market;
import com.ramika.stocktrading.marketservice.repository.MarketRepository;

@Service
public class MarketService {

    private final MarketRepository marketRepository;

    public MarketService(MarketRepository marketRepository) {
        this.marketRepository = marketRepository;
    }

    public Market createStock(Market stock) {
        return marketRepository.save(stock);
    }

    public List<Market> getAllStocks() {
        return marketRepository.findAll();
    }

    public Market placeOrder(String stockSymbol, int quantity) {
        Market stock = marketRepository
                .findByStockSymbolIgnoreCase(stockSymbol)
                .orElseThrow(() -> new RuntimeException("Stock not found"));

        if (quantity <= 0) {
            throw new RuntimeException("Quantity must be greater than zero");
        }

        if (stock.getAvailableQuantity() < quantity) {
            throw new RuntimeException("Not enough stock available");
        }

        stock.setAvailableQuantity(
                stock.getAvailableQuantity() - quantity
        );

        return marketRepository.save(stock);
    }
}