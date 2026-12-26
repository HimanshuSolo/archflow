package com.archflow.identity.repository;

import com.archflow.identity.domain.User;
import java.util.Optional;

public interface UserRepository {
    void save(User user);
    Optional<User> findByEmail(String email);  // either return empty or the user with the given email
}
