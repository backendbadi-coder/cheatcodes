package com.example.shop.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record NewProductRequest(
        @NotBlank @Size(max = 50) String name,
        @NotBlank String category,
        @Positive(message = "price must be greater than 0") int price) {
}
