package com.archflow.identity.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Email must not be blank") @Email(message = "Email must be valid") String email,
        @NotBlank(message = "Password must not be blank") @Size(min = 15, max = 128, message = "Password must be 15 to 128 characters") String password,

        @NotBlank(message = "Full name must not be blank") String fullName) {
}
