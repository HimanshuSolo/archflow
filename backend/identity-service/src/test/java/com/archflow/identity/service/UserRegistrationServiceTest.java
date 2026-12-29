package com.archflow.identity.service;

import com.archflow.identity.PostgresTestConfiguration;
import com.archflow.identity.domain.User;
import com.archflow.identity.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Import(PostgresTestConfiguration.class)
class UserRegistrationServiceTest {

    private final UserRegistrationService registrationService;
    private final UserRepository userRepository;

    @Autowired
    UserRegistrationServiceTest(
            UserRegistrationService registrationService,
            UserRepository userRepository) {
        this.registrationService = registrationService;
        this.userRepository = userRepository;
    }

    @Test
    void registersUserInTheInjectedRepository() {
        User registered = registrationService.register(
                "lesson3@example.com", "Lesson Three");

        User stored = userRepository.findByEmail(registered.getEmail())
                .orElseThrow();

        assertEquals(registered.getEmail(), stored.getEmail());
        assertEquals(registered.getFullName(), stored.getFullName());
    }
}