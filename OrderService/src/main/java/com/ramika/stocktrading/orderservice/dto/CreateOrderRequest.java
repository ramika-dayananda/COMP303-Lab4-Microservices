package com.ramika.stocktrading.orderservice.dto;

public class CreateOrderRequest {

    private String userId;
    private String stockSymbol;
    private int quantity;

    public CreateOrderRequest() {
    }

    public CreateOrderRequest(String userId, String stockSymbol, int quantity) {
        this.userId = userId;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public void setStockSymbol(String stockSymbol) {
        this.stockSymbol = stockSymbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}