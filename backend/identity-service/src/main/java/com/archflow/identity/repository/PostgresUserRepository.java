package com.archflow.identity.repository;

import com.archflow.identity.domain.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class PostgresUserRepository implements UserRepository {
    private final JpaUserRepository jpaUserRepository;

    public PostgresUserRepository(JpaUserRepository jpaUserRepository) {
        this.jpaUserRepository = jpaUserRepository;
    }

    @Override
    public void save(User user) {
        jpaUserRepository.save(new UserEntity(user.getEmail(), user.getFullName()));
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpaUserRepository.findByEmail(email).map(userEntity -> new User(userEntity.getEmail(), userEntity.getFullName()));
    }
}