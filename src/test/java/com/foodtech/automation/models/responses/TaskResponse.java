package com.foodtech.automation.models.responses;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public record TaskResponse(
        Long id,
        Long orderId,
        String station,
        String tableNumber,
        List<Map<String, String>> products,
        String createdAt,
        String status,
        String startedAt,
        String completedAt
) {

    public LocalDateTime createdAtValue() {
        return LocalDateTime.parse(createdAt);
    }

    public Set<String> productNames() {
        return products.stream()
                .map(product -> product.get("name"))
                .collect(Collectors.toSet());
    }
}
