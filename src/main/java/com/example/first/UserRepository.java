package com.example.first;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface UserRepository extends MongoRepository<User, String> {
    User findByUsername(String username);
    @Query("{ 'password' : { $gt: ?0 } }")
    List<User> findByPasswordGreaterThan(Integer password);
}

