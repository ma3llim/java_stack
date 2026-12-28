package com.sameer.ai_store.dto;

public record Customer(
        String id,
        String name,
        String email,
        boolean vip
) {
}
