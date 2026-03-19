package com.foodtech.automation.models.fixtures;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public record MixedOrderFixture(String tableNumber, List<ProductFixture> products) {

    public Set<String> expectedStations() {
        return products.stream()
                .map(ProductFixture::station)
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    public List<ProductFixture> productsForStation(String station) {
        return products.stream()
                .filter(product -> product.station().equals(station))
                .toList();
    }
}
