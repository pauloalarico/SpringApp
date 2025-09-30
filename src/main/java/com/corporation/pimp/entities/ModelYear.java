package com.corporation.pimp.entities;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelYear {
    @JsonAlias("codigo") private String yearCode;
    @JsonAlias("nome") private String yearName;

    public ModelYear(String yearCode, String yearName) {
        this.yearCode = yearCode;
        this.yearName = yearName;
    }

    public ModelYear() {
    }

    public String getYearCode() {
        return yearCode;
    }

    public void setYearCode(String yearCode) {
        this.yearCode = yearCode;
    }

    public String getYearName() {
        return yearName;
    }

    public void setYearName(String yearName) {
        this.yearName = yearName;
    }

    @Override
    public String toString() {
        return "yearCode='" + yearCode + '\'' +
                ", yearName='" + yearName + '\'' +
                '}';
    }
}
