package com.ramika.stocktrading.accountservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ramika.stocktrading.accountservice.entity.User;
import com.ramika.stocktrading.accountservice.repository.UserRepository;

@Service
public class AccountService {

    private final UserRepository userRepository;

    public AccountService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User reserveFunds(String userId, double amount) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (amount <= 0) {
            throw new RuntimeException("Amount must be greater than zero");
        }

        if (user.getAccountBalance() < amount) {
            throw new RuntimeException("Insufficient account balance");
        }

        user.setAccountBalance(user.getAccountBalance() - amount);

        return userRepository.save(user);
    }
}