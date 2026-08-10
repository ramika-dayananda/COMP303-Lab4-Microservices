package com.ramika.stocktrading.marketservice.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.ramika.stocktrading.marketservice.entity.Market;

public interface MarketRepository extends MongoRepository<Market, String> {

    Optional<Market> findByStockSymbolIgnoreCase(String stockSymbol);
}