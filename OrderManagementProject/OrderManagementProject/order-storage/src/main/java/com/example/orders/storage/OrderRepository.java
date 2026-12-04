package com.example.orders.storage;

import com.example.orders.model.Product;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class OrderRepository<T extends Product> {
    // Внутрішнє сховище не експортується як окремий тип API.
    private final List<T> products = new CopyOnWriteArrayList<>();

    public void save(T product) {
        if (product == null) throw new IllegalArgumentException("Cannot save null product");
        products.add(product);
    }
    public List<T> findAll() { return List.copyOf(products); }
    public long count() { return products.size(); }
}
