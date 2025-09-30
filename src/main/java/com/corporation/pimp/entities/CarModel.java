package com.corporation.pimp.entities;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CarModel {
    @JsonAlias("codigo") private Integer modelCode;
    @JsonAlias("nome") private String modelName;

    public CarModel() {}

    public CarModel(Integer modelCode, String modelName) {
        this.modelCode = modelCode;
        this.modelName = modelName;
    }

    public Integer getModelCode() {
        return modelCode;
    }

    public void setModelCode(Integer modelCode) {
        this.modelCode = modelCode;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    @Override
    public String toString() {
        return "Code: " + modelCode +
                ", Model: '" + modelName + '\'' +
                '}';
    }
}
