package com.sweetshop.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "sweets")
@Data
public class Sweet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private double price;
    private int quantity;

    public Sweet() {}

    public Sweet(Long id, String name, String category, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    // getters & setters
}
