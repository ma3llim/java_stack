package com.sameer.ai_store.data;

public record Product(
        String name,
        double price,
        int inStock,
        int maxPerOrder,
        String description
) {
}
