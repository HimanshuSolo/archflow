package com.archflow.identity.service;

import com.archflow.identity.domain.User;
import com.archflow.identity.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserRegistrationService {

    private final UserRepository userRepository;

    public UserRegistrationService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(String email, String fullName) {
        User user = new User(email, fullName);
        userRepository.save(user);
        return user;
    }
}