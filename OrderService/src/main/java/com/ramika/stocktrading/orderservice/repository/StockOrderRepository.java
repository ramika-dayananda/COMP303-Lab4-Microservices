package com.ramika.stocktrading.orderservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.ramika.stocktrading.orderservice.entity.StockOrder;

public interface StockOrderRepository
        extends MongoRepository<StockOrder, String> {
}