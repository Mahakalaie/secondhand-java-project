package com.example.secondhand.service;

import com.example.secondhand.dto.advertisement.AdvertisementCreateRequest;
import com.example.secondhand.dto.advertisement.AdvertisementCreatedResponse;
import com.example.secondhand.dto.advertisement.AdvertisementListResponse;
import com.example.secondhand.entity.*;
import com.example.secondhand.exception.NotAllowedException;
import com.example.secondhand.exception.NotFoundException;
import com.example.secondhand.repository.AdvertisementRepository;
import com.example.secondhand.repository.CategoryRepository;
import com.example.secondhand.repository.CityRepository;
import com.example.secondhand.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AdvertisementService {

    private final AdvertisementRepository advertisementRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final CityRepository cityRepository;

    public AdvertisementService(AdvertisementRepository advertisementRepository, UserRepository userRepository,
                                CategoryRepository categoryRepository, CityRepository cityRepository) {
        this.advertisementRepository = advertisementRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.cityRepository = cityRepository;
    }

    @Transactional
    public AdvertisementCreatedResponse create(AdvertisementCreateRequest request, Integer userId) {
        Optional<User> foundUser = userRepository.findById(userId);

        if (foundUser.isEmpty()) {
            throw new NotFoundException("User not found");
        }

        User user = foundUser.get();

        if(UserStatus.ACTIVE != user.getUserStatus()) {
            throw new NotAllowedException("Can't create advertisement because account is not active");
        }

        if(UserRole.ADMIN == user.getUserRole()) {
            throw new NotAllowedException("Admins can't create advertisements");
        }

        Optional<Category> foundCategory = categoryRepository.findById(request.getCategoryId());

        if(foundCategory.isEmpty()) {
            throw new NotFoundException("Category not found");
        }

        Category category = foundCategory.get();

        Optional<City> foundCity = cityRepository.findById(request.getCityId());

        if(foundCity.isEmpty()) {
            throw new NotFoundException("City not found");
        }

        City city = foundCity.get();

        Advertisement advertisement = new Advertisement(request.getTitle(), request.getDescription(), request.getPrice(),
                user, category, city);

        Advertisement savedAd = advertisementRepository.save(advertisement);

        return new AdvertisementCreatedResponse(savedAd.getId(), category.getId());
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
