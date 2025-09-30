package com.corporation.pimp.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ModelApi implements IModelApi {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public <T> T model(String json, Class<T> object) {
        try {
            JsonNode jsonNode = objectMapper.readTree(json);
            return objectMapper.treeToValue(jsonNode, object);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

    }
}
