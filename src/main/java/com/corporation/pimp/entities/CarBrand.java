package com.corporation.pimp.entities;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CarBrand {
    @JsonAlias("codigo") private String carDocument;
    @JsonAlias("nome") private String name;

   public CarBrand(){}

    public CarBrand(String carDocument, String name) {
        this.carDocument = carDocument;
        this.name = name;
    }

    public String getCarDocument() {
        return carDocument;
    }

    public void setCarDocument(String carDocument) {
        this.carDocument = carDocument;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Code: " + carDocument + '\'' +
                ", brand = " + name + '\'';
    }
}
