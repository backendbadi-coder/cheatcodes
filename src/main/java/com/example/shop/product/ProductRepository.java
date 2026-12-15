package com.example.shop.product;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // ★ CHEAT CODE #7: return a projection instead of the entity
    List<ProductSummary> findByCategory(String category);

    List<ProductPrice> findByPriceLessThan(int max);
}
