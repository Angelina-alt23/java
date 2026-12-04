package com.example.orders.model;

import lombok.Builder;
import lombok.Getter;

@Getter
public class Electronics extends Product {
    private final String brand;
    private final int warrantyMonths;

    @Builder
    public Electronics(String id, String name, double price, String brand, int warrantyMonths) {
        super(id, name, price);
        if (warrantyMonths < 0) throw new IllegalArgumentException("Warranty cannot be negative");
        this.brand = brand; this.warrantyMonths = warrantyMonths;
    }
    @Override public String toString() {
        return "Електроніка: " + getName() + ", бренд " + brand + ", гарантія " + warrantyMonths + " міс., " + getPrice() + " грн";
    }
}
