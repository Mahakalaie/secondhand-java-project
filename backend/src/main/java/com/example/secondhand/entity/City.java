package com.example.secondhand.entity;

public class City {
    private Integer id;
    private String name;

    public City(String name) {
        this.name = name;
    }

    public City() {}

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
