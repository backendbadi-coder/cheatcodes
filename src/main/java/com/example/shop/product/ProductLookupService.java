package com.example.shop.product;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class ProductLookupService {

    private static final Logger log = LoggerFactory.getLogger(ProductLookupService.class);

    private final ProductRepository repo;

    public ProductLookupService(ProductRepository repo) {
        this.repo = repo;
    }

    // ★ CHEAT CODE #8: the result is cached per name
    @Cacheable("products")
    public Product findByName(String name) {
        log.info("Loading {} from DB...", name);
        sleep(2000); // pretend this is a slow query
        return repo.findByName(name).orElse(null);
    }

    @CacheEvict(value = "products", allEntries = true)
    public void clearCache() {
        log.info("Cache cleared");
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
