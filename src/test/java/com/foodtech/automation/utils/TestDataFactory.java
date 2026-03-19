package com.foodtech.automation.utils;

import com.foodtech.automation.models.fixtures.MixedOrderFixture;
import com.foodtech.automation.models.fixtures.SeededOperatorCredentials;

public final class TestDataFactory {

    private static final String SEEDED_OPERATOR_PATH = "testdata/auth/seeded-operator.json";
    private static final String MIXED_ORDER_PATH = "testdata/orders/mixed-order.json";

    private TestDataFactory() {
    }

    public static SeededOperatorCredentials seededOperatorCredentials() {
        return JsonSupport.readResource(SEEDED_OPERATOR_PATH, SeededOperatorCredentials.class);
    }

    public static MixedOrderFixture mixedOrderFixture() {
        return JsonSupport.readResource(MIXED_ORDER_PATH, MixedOrderFixture.class);
    }
}
