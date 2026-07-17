package com.example.secondhand.controller;

import com.example.secondhand.dto.city.CityResponse;
import com.example.secondhand.entity.City;
import com.example.secondhand.repository.CityRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/cities")
public class CityController {

    private final CityRepository cityRepository;

    public CityController(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    @GetMapping
    public List<CityResponse> getAllCities() {

        List<City> cities = cityRepository.findAll();

        List<CityResponse> responses = new ArrayList<>();

        for (City city : cities) {
            CityResponse response = new CityResponse(city.getId(), city.getName());
            responses.add(response);
        }

        return responses;
    }
}