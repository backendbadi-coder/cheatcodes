package com.example.shop.blog;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService service;

    public AuthorController(AuthorService service) {
        this.service = service;
    }

    @GetMapping("/slow")
    public AuthorService.LoadResult slow() {
        return service.slow();
    }

    @GetMapping("/fast")
    public AuthorService.LoadResult fast() {
        return service.fast();
    }

    @GetMapping("/sample")
    public List<AuthorService.AuthorView> sample(@RequestParam(defaultValue = "5") int limit) {
        return service.sample(limit);
    }
}
