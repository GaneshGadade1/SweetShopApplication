package com.sweetshop.model;

import lombok.Data;

@Data
public class Sweet {
    private Long id;
    private String name;
    private String category;
    private double price;
    private int quantity;

    public Sweet(Long id, String name, String category, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
