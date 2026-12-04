package com.example.orders.model;

public abstract class Product {
    private final String id;
    private final String name;
    private final double price;

    protected Product(String id, String name, double price) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Product id cannot be empty");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Product name cannot be empty");
        if (!Double.isFinite(price) || price < 0) throw new IllegalArgumentException("Price must be a non-negative number");
        this.id = id; this.name = name; this.price = price;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    @Override public String toString() { return name + " (" + String.format("%.2f", price) + " грн)"; }
}
