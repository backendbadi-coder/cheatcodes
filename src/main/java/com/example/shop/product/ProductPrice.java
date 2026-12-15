package com.example.shop.product;

/** Record (DTO) projection. Parameter names match Product's properties. */
public record ProductPrice(String name, int price, String category) {
}
