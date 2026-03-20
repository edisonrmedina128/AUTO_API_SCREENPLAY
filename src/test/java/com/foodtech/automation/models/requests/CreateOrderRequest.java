package com.foodtech.automation.models.requests;

import java.util.List;

public record CreateOrderRequest(String tableNumber, List<ProductRequest> products) {
}
