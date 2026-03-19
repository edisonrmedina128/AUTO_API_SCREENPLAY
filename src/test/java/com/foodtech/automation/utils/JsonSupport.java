package com.foodtech.automation.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;

import java.io.IOException;
import java.io.InputStream;

public final class JsonSupport {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    private JsonSupport() {
    }

    public static ObjectMapper objectMapper() {
        return OBJECT_MAPPER;
    }

    public static <T> T readResource(String resourcePath, Class<T> targetType) {
        try (InputStream inputStream = JsonSupport.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IllegalStateException("Fixture resource not found: " + resourcePath);
            }
            return OBJECT_MAPPER.readValue(inputStream, targetType);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load fixture resource: " + resourcePath, exception);
        }
    }

    public static <T> T readBody(Response response, Class<T> targetType) {
        try {
            return OBJECT_MAPPER.readValue(response.asString(), targetType);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to deserialize API response into " + targetType.getSimpleName(), exception);
        }
    }

    public static <T> T readBody(Response response, TypeReference<T> targetType) {
        try {
            return OBJECT_MAPPER.readValue(response.asString(), targetType);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to deserialize API response list", exception);
        }
    }

    public static String toJson(Object payload) {
        if (payload == null) {
            return "<none>";
        }

        if (payload instanceof String text) {
            return text;
        }

        try {
            return OBJECT_MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(payload);
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Unable to serialize payload for report evidence", exception);
        }
    }
}
