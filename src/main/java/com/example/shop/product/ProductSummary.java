package com.example.shop.product;

/** Interface projection: only name and price are selected. */
public interface ProductSummary {

    String getName();

    int getPrice();

    Long getId();
}
