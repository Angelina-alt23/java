package com.example.orders.processing;

import com.example.orders.model.Product;
import com.example.orders.storage.OrderRepository;

public class OrderProcessor<T extends Product> {
    private final OrderRepository<T> repository;

    public OrderProcessor(OrderRepository<T> repository) { this.repository = repository; }

    public void process(T product) throws InvalidOrderException {
        if (product == null) throw new InvalidOrderException("Замовлення не може містити null.");
        if (product.getPrice() <= 0) throw new InvalidOrderException("Ціна товару має бути більшою за 0.");
        repository.save(product);
        System.out.printf("[%s] Оброблено замовлення: %s%n",
                Thread.currentThread().getName(), product);
    }
}
