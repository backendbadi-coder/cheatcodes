package com.example.shop.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.shop.product.Product;
import com.example.shop.product.ProductRepository;

/** Adds sample products at startup so every demo has data to show. */
@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository repo;

    public DataSeeder(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() > 0) {
            return;
        }
        repo.save(new Product("Laptop", "electronics", 75000));
        repo.save(new Product("Keyboard", "electronics", 1500));
        repo.save(new Product("Mouse", "electronics", 800));
        repo.save(new Product("Monitor", "electronics", 12000));
        repo.save(new Product("Desk", "furniture", 9000));
        repo.save(new Product("Chair", "furniture", 6500));
        repo.save(new Product("Lamp", "furniture", 1200));
        repo.save(new Product("Notebook", "stationery", 60));
        repo.save(new Product("Pen", "stationery", 20));
        repo.save(new Product("Backpack", "accessories", 2200));
    }
}
