package com.store.digital_store.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;        // e.g., "Java Mastery eBook"
    private String description; // e.g., "Learn Java in 30 days"
    private Double price;       // e.g., 19.99
    private String imageUrl;    // URL to the book cover
}