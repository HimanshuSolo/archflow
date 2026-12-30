package com.archflow.identity.repository;

import com.archflow.identity.domain.User;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import java.util.UUID;;

public class InMemoryUserRepository implements UserRepository {
    private final Map<String, User> users = new ConcurrentHashMap<>();

    @Override
    public boolean insertIfAbsent(User user, String passwordHash) {
        return users.putIfAbsent(user.getEmail(), user) == null;
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return Optional.ofNullable(users.get(email));
    }
    
}
