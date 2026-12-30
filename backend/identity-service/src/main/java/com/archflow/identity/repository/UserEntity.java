package com.archflow.identity.repository;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "users")


public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String email;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "password_hash")
    private String passwordHash;

    protected UserEntity() {
        // default constructor for jpa...
    }

    public UserEntity(String email, String fullName){
        this.email = email;
        this.fullName = fullName;
    }

    public String getEmail(){
        return email;
    }
    public String getFullName(){
        return fullName;
    }
    public String getPasswordHash(){
        return passwordHash;
    }
}
