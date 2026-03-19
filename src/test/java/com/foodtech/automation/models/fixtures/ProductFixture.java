package com.foodtech.automation.models.fixtures;

public record ProductFixture(String name, String type) {

    public String station() {
        return switch (type) {
            case "DRINK" -> "BAR";
            case "HOT_DISH" -> "HOT_KITCHEN";
            case "COLD_DISH" -> "COLD_KITCHEN";
            default -> throw new IllegalArgumentException("Unsupported product type for station mapping: " + type);
        };
    }
}
