package com.corporation.pimp.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

public class GenericModel{
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static <T> List<T> model(String json, TypeReference<List<T>> list) {
        try {
            return objectMapper.readValue(json, list);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
   }

    public static <T> List<T> modelNode (String json, TypeReference<List<T>> list) {
        try {
            JsonNode jsonNode = objectMapper.readTree(json);
            return objectMapper.treeToValue(jsonNode.get("modelos"), list);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public static <T> T modelClass (String json, Class<T> obj) {
        try {
            return objectMapper.readValue(json, obj);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
