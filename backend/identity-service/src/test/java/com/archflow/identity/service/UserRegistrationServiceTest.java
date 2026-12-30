package com.archflow.identity.service;

import com.archflow.identity.PostgresTestConfiguration;
import com.archflow.identity.domain.User;
import com.archflow.identity.repository.JpaUserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Import(PostgresTestConfiguration.class)
class UserRegistrationServiceTest {

    private final UserRegistrationService registrationService;
    private final JpaUserRepository jpaUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    UserRegistrationServiceTest(
            UserRegistrationService registrationService,
            JpaUserRepository jpaUserRepository,
            PasswordEncoder passwordEncoder) {
        this.registrationService = registrationService;
        this.jpaUserRepository = jpaUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Test
    void registersUserInTheInjectedRepository() {
        String rawPassword = "example-only-passphrase";
        User registered = registrationService.register(
                "lesson7@example.com", "Lesson Seven", rawPassword);

        var stored = jpaUserRepository.findByEmail(registered.getEmail())
                .orElseThrow();

        assertEquals(registered.getEmail(), stored.getEmail());
        assertEquals(registered.getFullName(), stored.getFullName());

        String storedHash = jpaUserRepository.findByEmail(registered.getEmail())
                .orElseThrow()
                .getPasswordHash();

        assertTrue(storedHash.startsWith("$argon2id$"));
        assertTrue(passwordEncoder.matches(rawPassword, storedHash));

        assertThrows(DuplicateEmailException.class, () ->
                registrationService.register(
                        registered.getEmail(), "Different Name", "another-example-passphrase"));

        assertEquals(storedHash, jpaUserRepository.findByEmail(registered.getEmail())
                .orElseThrow()
                .getPasswordHash());
    }
}