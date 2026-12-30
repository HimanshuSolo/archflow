package com.archflow.identity.service;

import com.archflow.identity.domain.User;
import com.archflow.identity.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class UserRegistrationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserRegistrationService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(String email, String fullName, String password) {
        User user = new User(email, fullName);
        String passwordHash = passwordEncoder.encode(password);
        if(!userRepository.insertIfAbsent(user, passwordHash)) {
            throw new DuplicateEmailException();
        }
        return user;
    }
}