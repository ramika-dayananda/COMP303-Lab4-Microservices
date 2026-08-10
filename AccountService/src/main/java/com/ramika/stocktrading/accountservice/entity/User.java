package com.ramika.stocktrading.accountservice.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Represents a user account stored in MongoDB.
 */
@Document(collection = "users")
public class User {

    @Id
    private String id;

    private String username;
    private String password;
    private String typeOfUser;
    private double accountBalance;

    public User() {
    }

    public User(String id, String username, String password,
            String typeOfUser, double accountBalance) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.typeOfUser = typeOfUser;
        this.accountBalance = accountBalance;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getTypeOfUser() {
        return typeOfUser;
    }

    public void setTypeOfUser(String typeOfUser) {
        this.typeOfUser = typeOfUser;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }
}