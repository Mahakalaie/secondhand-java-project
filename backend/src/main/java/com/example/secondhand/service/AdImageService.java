package com.example.secondhand.service;

import com.example.secondhand.dto.adImage.AdImageRequest;
import com.example.secondhand.entity.*;
import com.example.secondhand.exception.NotAllowedException;
import com.example.secondhand.exception.NotFoundException;
import com.example.secondhand.repository.AdImageRepository;
import com.example.secondhand.repository.AdvertisementRepository;
import com.example.secondhand.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdImageService {

    private final AdImageRepository adImageRepository;
    private final AdvertisementRepository advertisementRepository;
    private final UserRepository userRepository;

    public AdImageService(AdImageRepository adImageRepository, AdvertisementRepository advertisementRepository,
                          UserRepository userRepository) {
        this.adImageRepository = adImageRepository;
        this.advertisementRepository = advertisementRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public void add(AdImageRequest request, Integer userId) {
        Optional<User> foundUser = userRepository.findById(userId);

        if (foundUser.isEmpty()) {
            throw new NotFoundException("User not found");
        }

        User user = foundUser.get();

        if(UserStatus.ACTIVE != user.getUserStatus()) {
            throw new NotAllowedException("Can't add image because account is not active");
        }

        if(UserRole.ADMIN == user.getUserRole()) {
            throw new NotAllowedException("Admins can't add images to advertisements");
        }
        Optional<Advertisement> foundAd = advertisementRepository.findById(request.getAdvertisementId());

        if(foundAd.isEmpty()) {
            throw new NotFoundException("No ad found to add image to");
        }

        Advertisement advertisement = foundAd.get();

        if(!userId.equals(advertisement.getOwner().getId())) {
            throw new NotAllowedException("You are not the owner of this advertisement. So you can't add images to it.");
        }

        AdImage adImage = new AdImage(request.getUrl(), advertisement);

        adImageRepository.save(adImage);
    }

    @Transactional
    public void deleteAll(Integer advertisementId, Integer userId) {
        Optional<User> foundUser = userRepository.findById(userId);

        if (foundUser.isEmpty()) {
            throw new NotFoundException("User not found");
        }

        User user = foundUser.get();

        if (UserStatus.ACTIVE != user.getUserStatus()) {
            throw new NotAllowedException("Can't delete images because account is not active");
        }

        if (UserRole.ADMIN == user.getUserRole()) {
            throw new NotAllowedException("Admins can't delete images from advertisements");
        }

        Optional<Advertisement> foundAd = advertisementRepository.findById(advertisementId);

        if (foundAd.isEmpty()) {
            throw new NotFoundException("No ad found to delete images from");
        }

        Advertisement advertisement = foundAd.get();

        if (!userId.equals(advertisement.getOwner().getId())) {
            throw new NotAllowedException("You are not the owner of this advertisement. So you can't delete its images.");
        }

        adImageRepository.deleteAllByAdvertisementId(advertisementId);
    }
}
