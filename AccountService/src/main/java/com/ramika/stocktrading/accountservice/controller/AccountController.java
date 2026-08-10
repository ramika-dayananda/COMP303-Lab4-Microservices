package com.ramika.stocktrading.accountservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ramika.stocktrading.accountservice.dto.ReserveFundsRequest;
import com.ramika.stocktrading.accountservice.entity.User;
import com.ramika.stocktrading.accountservice.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User savedUser = accountService.createUser(user);
        return ResponseEntity.ok(savedUser);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(accountService.getAllUsers());
    }

    @PostMapping("/reserve")
    public ResponseEntity<?> reserveFunds(
            @RequestBody ReserveFundsRequest request) {

        try {
            User updatedUser = accountService.reserveFunds(
                    request.getUserId(),
                    request.getAmount()
            );

            return ResponseEntity.ok(updatedUser);

        } catch (RuntimeException exception) {
            return ResponseEntity.badRequest()
                    .body(exception.getMessage());
        }
    }
}//enabled discovery client 