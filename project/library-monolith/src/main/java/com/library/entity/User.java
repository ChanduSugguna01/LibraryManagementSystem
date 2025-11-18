package com.library.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a User entity registered in the library.
 */
@Entity
@Data
@NoArgsConstructor
@Table(name = "library_user") // Renamed to avoid conflicts with reserved keywords
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String membershipType; // e.g., "STANDARD", "PREMIUM"

    public User(String name, String email, String membershipType) {
        this.name = name;
        this.email = email;
        this.membershipType = membershipType;
    }
}
