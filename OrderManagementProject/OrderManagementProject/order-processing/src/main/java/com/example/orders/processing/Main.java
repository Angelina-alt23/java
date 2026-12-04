package com.example.orders.processing;

import com.example.orders.model.Clothing;
import com.example.orders.model.Electronics;
import com.example.orders.model.Product;
import com.example.orders.storage.OrderRepository;
import com.example.orders.sync.OrderTaskRunner;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {
        OrderRepository<Product> repository = new OrderRepository<>();
        OrderProcessor<Product> processor = new OrderProcessor<>(repository);

        List<Product> orders = new ArrayList<>();
        // Посилання на методи для генерації об'єктів.
        orders.add(ProductGenerator.createClothing());
        orders.add(ProductGenerator.createClothing());
        orders.add(ProductGenerator.createElectronics());
        orders.add(ProductGenerator.createElectronics());

        Consumer<Product> orderAction = product -> {
            try {
                processor.process(product);
            } catch (InvalidOrderException e) {
                System.err.println("Помилка замовлення: " + e.getMessage());
            }
        };

        System.out.println("=== Багатопотокова обробка замовлень ===");
        try (OrderTaskRunner runner = new OrderTaskRunner(3)) {
            // Лямбда-вираз створює завдання, method reference передає метод обробки.
            orders.forEach(product -> runner.submit(() -> orderAction.accept(product)));
        }

        System.out.println("\n=== Фільтрація за типом ===");
        orders.stream()
                .filter(product -> product instanceof Clothing)
                .forEach(System.out::println); // посилання на метод

        System.out.println("\n=== Усі збережені замовлення ===");
        repository.findAll().forEach(System.out::println);
        System.out.println("Кількість збережених замовлень: " + repository.count());
    }
}
