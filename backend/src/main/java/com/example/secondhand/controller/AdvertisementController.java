package com.example.secondhand.controller;

import com.example.secondhand.dto.advertisement.AdvertisementListResponse;
import com.example.secondhand.service.AdvertisementService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/advertisements")
public class AdvertisementController {

    private AdvertisementService advertisementService;

    public AdvertisementController(AdvertisementService advertisementService) {
        this.advertisementService = advertisementService;
    }

    @GetMapping
    public List<AdvertisementListResponse> getActiveAdvertisements() {
        return advertisementService.getActiveAdvertisements();
    }
}