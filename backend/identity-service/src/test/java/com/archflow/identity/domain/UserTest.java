package com.archflow.identity.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UserTest {

    @Test
    void storesEmailAndFullName() {
        User user = new User("himanshu@example.com", "Himanshu");

        assertEquals("himanshu@example.com", user.getEmail());
        assertEquals("Himanshu", user.getFullName());
    }

    @Test
    void rejectsBlankEmail() {
        assertThrows(IllegalArgumentException.class,
                () -> new User("   ", "Himanshu"));
    }

    @Test
    void rejectsNullEmail() {
        assertThrows(IllegalArgumentException.class,
                () -> new User(null, "Himanshu"));
    }

    @Test
    void rejectsBlankFullName() {
        assertThrows(IllegalArgumentException.class,
                () -> new User("himanshu@example.com", ""));
    }

    @Test
    void rejectsNullFullName() {
        assertThrows(IllegalArgumentException.class,
                () -> new User("himanshu@example.com", null));
    }
}