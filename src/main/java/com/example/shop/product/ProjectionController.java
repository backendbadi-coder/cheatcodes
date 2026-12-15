package com.example.shop.product;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProjectionController {

    private final ProductRepository repo;

    public ProjectionController(ProductRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/product-summaries")
    public List<ProductSummary> summaries(@RequestParam String category) {
        return repo.findByCategory(category);
    }

    @GetMapping("/cheap-products")
    public List<ProductPrice> cheap(@RequestParam int max) {
        return repo.findByPriceLessThan(max);
    }
}
