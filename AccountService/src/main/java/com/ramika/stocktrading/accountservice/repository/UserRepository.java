package com.ramika.stocktrading.accountservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.ramika.stocktrading.accountservice.entity.User;

public interface UserRepository extends MongoRepository<User, String> {
}