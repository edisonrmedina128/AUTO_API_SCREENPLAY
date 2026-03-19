package com.foodtech.automation.models.responses;

public record CreateOrderResponse(String tableNumber, Integer tasksCreated, String message) {
}
