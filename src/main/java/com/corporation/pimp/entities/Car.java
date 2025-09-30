package com.corporation.pimp.entities;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Car {
    @JsonAlias("Valor")private String value;
    @JsonAlias("Marca")private String brand;
    @JsonAlias("Modelo")private String model;
    @JsonAlias("AnoModelo")private String yearModel;
    @JsonAlias("Combustivel")private String fuelType;

    public Car() {
    }

    public Car(String value, String brand, String model, String yearModel, String fuelType) {
        this.value = value;
        this.brand = brand;
        this.model = model;
        this.yearModel = yearModel;
        this.fuelType = fuelType;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getYearModel() {
        return yearModel;
    }

    public void setYearModel(String yearModel) {
        this.yearModel = yearModel;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    @Override
    public String toString() {
        return "Car{" + "value=" + value +
                ", brand='" + brand + " " +
                ", model='" + model  + " " +
                ", yearModel='" + yearModel + " " +
                ", fuelType='" + fuelType +
                '}';
    }
}
