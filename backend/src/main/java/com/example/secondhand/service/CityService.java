package com.example.secondhand.service;

import com.example.secondhand.dto.city.CityResponse;
import com.example.secondhand.entity.City;
import com.example.secondhand.repository.CityRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CityService {

    private final CityRepository cityRepository;

    public CityService(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    @Transactional(readOnly = true)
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
