package com.example.shop.product;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/lookup")
public class LookupController {

    private final ProductLookupService service;

    public LookupController(ProductLookupService service) {
        this.service = service;
    }

    @GetMapping("/{name}")
    public Product lookup(@PathVariable String name) {
        return service.findByName(name);
    }

    @DeleteMapping("/cache")
    public String clear() {
        service.clearCache();
        return "Cache cleared";
    }
}
