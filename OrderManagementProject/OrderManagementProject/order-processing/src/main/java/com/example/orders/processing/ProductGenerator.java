package com.example.orders.processing;

import com.example.orders.model.Clothing;
import com.example.orders.model.Electronics;
import com.github.javafaker.Faker;
import java.util.UUID;

public final class ProductGenerator {
    private static final Faker FAKER = new Faker();

    private ProductGenerator() {}

    public static Clothing createClothing() {
        return Clothing.builder()
                .id(UUID.randomUUID().toString())
                .name(FAKER.commerce().productName())
                .price(FAKER.number().randomDouble(2, 300, 5000))
                .size(FAKER.options().option("S", "M", "L", "XL"))
                .color(FAKER.color().name())
                .material(FAKER.options().option("бавовна", "поліестер", "льон"))
                .build();
    }

    public static Electronics createElectronics() {
        return Electronics.builder()
                .id(UUID.randomUUID().toString())
                .name(FAKER.options().option("Смартфон", "Навушники", "Планшет", "Монітор"))
                .price(FAKER.number().randomDouble(2, 1000, 30000))
                .brand(FAKER.company().name())
                .warrantyMonths(FAKER.number().numberBetween(12, 37))
                .build();
    }
}
