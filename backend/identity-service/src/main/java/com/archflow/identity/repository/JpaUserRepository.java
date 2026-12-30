package com.archflow.identity.repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;
import java.util.Optional;

public interface JpaUserRepository extends JpaRepository<UserEntity, UUID> {
    Optional<UserEntity> findByEmail(String email);

    @Transactional
    @Modifying
    @Query(value = """
            INSERT INTO users (id, email, full_name, password_hash)
            VALUES (:id, :email, :fullName, :passwordHash)
            ON CONFLICT ON CONSTRAINT users_email_unique DO NOTHING
            """, nativeQuery = true)
    int insertIfAbsent(
            @Param("id") UUID id,
            @Param("email") String email,
            @Param("fullName") String fullName,
            @Param("passwordHash") String passwordHash);
}
