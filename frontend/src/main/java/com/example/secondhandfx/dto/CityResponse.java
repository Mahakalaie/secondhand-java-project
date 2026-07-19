package com.example.secondhandfx.dto;

public class CityResponse {

    private Integer id;
    private String name;

    public CityResponse() {
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}