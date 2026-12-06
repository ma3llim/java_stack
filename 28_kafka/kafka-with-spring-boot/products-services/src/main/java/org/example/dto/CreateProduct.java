package org.example.dto;

import java.math.BigDecimal;

public record CreateProduct(
        String title,
        BigDecimal price,
        Integer quantity
) {
}