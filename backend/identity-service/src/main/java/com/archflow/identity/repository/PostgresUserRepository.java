package com.archflow.identity.repository;

import com.archflow.identity.domain.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class PostgresUserRepository implements UserRepository {
    private final JpaUserRepository jpaUserRepository;

    public PostgresUserRepository(JpaUserRepository jpaUserRepository) {
        this.jpaUserRepository = jpaUserRepository;
    }

    @Override
    public boolean insertIfAbsent(User user, String passwordHash) {
        return jpaUserRepository.insertIfAbsent(
                UUID.randomUUID(), user.getEmail(), user.getFullName(), passwordHash) == 1;
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpaUserRepository.findByEmail(email).map(userEntity -> new User(userEntity.getEmail(), userEntity.getFullName()));
    }
}