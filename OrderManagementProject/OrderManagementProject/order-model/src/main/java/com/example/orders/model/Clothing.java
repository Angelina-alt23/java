package com.example.orders.model;

import lombok.Builder;
import lombok.Getter;

@Getter
public class Clothing extends Product {
    private final String size;
    private final String color;
    private final String material;

    @Builder
    public Clothing(String id, String name, double price, String size, String color, String material) {
        super(id, name, price);
        this.size = size; this.color = color; this.material = material;
    }
    @Override public String toString() {
        return "Одяг: " + getName() + ", розмір " + size + ", колір " + color + ", " + getPrice() + " грн";
    }
}
