package com.example.secondhand.service;

import com.example.secondhand.dto.advertisement.AdvertisementListResponse;
import com.example.secondhand.entity.AdStatus;
import com.example.secondhand.entity.Advertisement;
import com.example.secondhand.repository.AdvertisementRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AdvertisementService {

    private AdvertisementRepository advertisementRepository;

    public AdvertisementService(AdvertisementRepository advertisementRepository) {
        this.advertisementRepository = advertisementRepository;
    }

    @Transactional(readOnly = true)
    public List<AdvertisementListResponse> getActiveAdvertisements() {

        List<Advertisement> advertisements = advertisementRepository.findAllByAdStatus(AdStatus.ACTIVE);

        List<AdvertisementListResponse> responses = new ArrayList<>();

        for (Advertisement advertisement : advertisements) {

            Integer id = advertisement.getId();
            String title = advertisement.getTitle();
            long price = advertisement.getPrice();
            String categoryName = advertisement.getCategory().getName();
            String cityName = advertisement.getCity().getName();
            String status = advertisement.getAdStatus().name();
            LocalDateTime createdAt = advertisement.getCreatedAt();

            AdvertisementListResponse response = new AdvertisementListResponse(id, title, price, categoryName, cityName, status, createdAt);

            responses.add(response);
        }

        return responses;
    }
}