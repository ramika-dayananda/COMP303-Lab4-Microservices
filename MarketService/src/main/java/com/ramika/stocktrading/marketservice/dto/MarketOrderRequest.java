package com.ramika.stocktrading.marketservice.dto;

public class MarketOrderRequest {

    private String stockSymbol;
    private int quantity;

    public MarketOrderRequest() {
    }

    public MarketOrderRequest(String stockSymbol, int quantity) {
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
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