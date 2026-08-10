package com.ramika.stocktrading.orderservice.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.ramika.stocktrading.orderservice.dto.AccountResponse;
import com.ramika.stocktrading.orderservice.dto.CreateOrderRequest;
import com.ramika.stocktrading.orderservice.dto.MarketOrderRequest;
import com.ramika.stocktrading.orderservice.dto.MarketResponse;
import com.ramika.stocktrading.orderservice.dto.ReserveFundsRequest;
import com.ramika.stocktrading.orderservice.entity.StockOrder;
import com.ramika.stocktrading.orderservice.repository.StockOrderRepository;

@Service
public class OrderService {

    private final StockOrderRepository stockOrderRepository;
    private final RestClient restClient;

    public OrderService(
            StockOrderRepository stockOrderRepository,
            RestClient restClient) {

        this.stockOrderRepository = stockOrderRepository;
        this.restClient = restClient;
    }

    public List<StockOrder> getAllOrders() {
        return stockOrderRepository.findAll();
    }

    public StockOrder createOrder(CreateOrderRequest request) {

        if (request.getUserId() == null || request.getUserId().isBlank()) {
            throw new RuntimeException("User ID is required");
        }

        if (request.getStockSymbol() == null
                || request.getStockSymbol().isBlank()) {
            throw new RuntimeException("Stock symbol is required");
        }

        if (request.getQuantity() <= 0) {
            throw new RuntimeException("Quantity must be greater than zero");
        }

        MarketResponse[] stocks = restClient.get()
                .uri("http://localhost:8082/api/market/stocks")
                .retrieve()
                .body(MarketResponse[].class);

        if (stocks == null) {
            throw new RuntimeException("Market Service returned no stocks");
        }

        MarketResponse selectedStock = null;

        for (MarketResponse stock : stocks) {
            if (stock.getStockSymbol()
                    .equalsIgnoreCase(request.getStockSymbol())) {

                selectedStock = stock;
                break;
            }
        }

        if (selectedStock == null) {
            throw new RuntimeException("Stock not found");
        }

        if (selectedStock.getAvailableQuantity() < request.getQuantity()) {
            throw new RuntimeException("Not enough stock available");
        }

        double pricePerShare = selectedStock.getCurrentPrice();
        double totalAmount = pricePerShare * request.getQuantity();

        ReserveFundsRequest reserveRequest =
                new ReserveFundsRequest(
                        request.getUserId(),
                        totalAmount);

        AccountResponse accountResponse = restClient.post()
                .uri("http://localhost:8081/api/accounts/reserve")
                .body(reserveRequest)
                .retrieve()
                .body(AccountResponse.class);

        if (accountResponse == null) {
            throw new RuntimeException(
                    "Account Service did not reserve the funds");
        }

        MarketOrderRequest marketOrderRequest =
                new MarketOrderRequest(
                        request.getStockSymbol(),
                        request.getQuantity());

        MarketResponse marketResponse = restClient.post()
                .uri("http://localhost:8082/api/market/place-order")
                .body(marketOrderRequest)
                .retrieve()
                .body(MarketResponse.class);

        if (marketResponse == null) {
            throw new RuntimeException(
                    "Market Service did not place the order");
        }

        StockOrder order = new StockOrder();

        order.setUserId(request.getUserId());
        order.setStockSymbol(
                request.getStockSymbol().toUpperCase());
        order.setQuantity(request.getQuantity());
        order.setPricePerShare(pricePerShare);
        order.setTotalAmount(totalAmount);
        order.setOrderStatus("COMPLETED");
        order.setCreatedAt(LocalDateTime.now());

        return stockOrderRepository.save(order);
    }
}