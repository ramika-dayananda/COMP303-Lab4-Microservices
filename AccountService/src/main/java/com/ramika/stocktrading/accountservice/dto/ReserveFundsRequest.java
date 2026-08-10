package com.ramika.stocktrading.accountservice.dto;

public class ReserveFundsRequest {

    private String userId;
    private double amount;

    public ReserveFundsRequest() {
    }

    public ReserveFundsRequest(String userId, double amount) {
        this.userId = userId;
        this.amount = amount;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
} //change this name is not correct 