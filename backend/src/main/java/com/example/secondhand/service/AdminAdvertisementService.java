package com.example.secondhand.service;

import com.example.secondhand.dto.advertisement.AdvertisementListResponse;
import com.example.secondhand.entity.*;
import com.example.secondhand.exception.NotAllowedException;
import com.example.secondhand.exception.NotFoundException;
import com.example.secondhand.repository.AdImageRepository;
import com.example.secondhand.repository.AdminReviewRepository;
import com.example.secondhand.repository.AdvertisementRepository;
import com.example.secondhand.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminAdvertisementService {

    private final AdvertisementRepository advertisementRepository;
    private final UserRepository userRepository;
    private final AdImageRepository adImageRepository;
    private final AdminReviewRepository adminReviewRepository;

    public AdminAdvertisementService(AdvertisementRepository advertisementRepository, UserRepository userRepository, AdImageRepository adImageRepository, AdminReviewRepository adminReviewRepository) {
        this.advertisementRepository = advertisementRepository;
        this.userRepository = userRepository;
        this.adImageRepository = adImageRepository;
        this.adminReviewRepository = adminReviewRepository;
    }

    @Transactional(readOnly = true)
    public List<AdvertisementListResponse> getPendingAdvertisements(Integer adminId) {

        checkAdmin(adminId);

        List<Advertisement> advertisements = advertisementRepository.findAllByAdStatusOrderByCreatedAtDesc(AdStatus.PENDING);

        List<AdvertisementListResponse> responses = new ArrayList<>();

        for (Advertisement advertisement : advertisements) {
            AdvertisementListResponse response = makeListResponse(advertisement);
            responses.add(response);
        }

        return responses;
    }

    @Transactional
    public void approveAdvertisement(Integer advertisementId, Integer adminId, String note) {

        User admin = checkAdmin(adminId);

        Optional<Advertisement> foundAdvertisement = advertisementRepository.findById(advertisementId);

        if (foundAdvertisement.isEmpty()) {
            throw new NotFoundException("Advertisement not found");
        }

        Advertisement advertisement = foundAdvertisement.get();

        if (advertisement.getAdStatus() != AdStatus.PENDING) {
            throw new NotAllowedException("Only pending advertisements can be approved");
        }

        advertisement.setAdStatus(AdStatus.ACTIVE);

        saveReview(admin, advertisement, AdminReviewStatus.APPROVED, note);
    }

    @Transactional
    public void rejectAdvertisement(Integer advertisementId, Integer adminId, String note) {

        User admin = checkAdmin(adminId);

        Optional<Advertisement> foundAdvertisement = advertisementRepository.findById(advertisementId);

        if (foundAdvertisement.isEmpty()) {
            throw new NotFoundException("Advertisement not found");
        }

        Advertisement advertisement = foundAdvertisement.get();

        if (advertisement.getAdStatus() != AdStatus.PENDING) {
            throw new NotAllowedException("Only pending advertisements can be rejected");
        }

        advertisement.setAdStatus(AdStatus.REJECTED);

        saveReview(admin, advertisement, AdminReviewStatus.REJECTED, note);
    }

    @Transactional
    public void deleteAdvertisement(Integer advertisementId, Integer adminId, String note) {

        User admin = checkAdmin(adminId);

        Optional<Advertisement> foundAdvertisement = advertisementRepository.findById(advertisementId);

        if (foundAdvertisement.isEmpty()) {
            throw new NotFoundException("Advertisement not found");
        }

        Advertisement advertisement = foundAdvertisement.get();

        if (advertisement.getAdStatus() == AdStatus.DELETED) {
            throw new NotAllowedException("Advertisement is already deleted");
        }

        advertisement.setAdStatus(AdStatus.DELETED);

        saveReview(admin, advertisement, AdminReviewStatus.DELETED, note);
    }

    private User checkAdmin(Integer adminId) {

        Optional<User> foundUser = userRepository.findById(adminId);

        if (foundUser.isEmpty()) {
            throw new NotFoundException("User not found");
        }

        User user = foundUser.get();

        if (user.getUserStatus() != UserStatus.ACTIVE) {
            throw new NotAllowedException("Account is not active");
        }

        if (user.getUserRole() != UserRole.ADMIN) {
            throw new NotAllowedException("Only admins can do this action");
        }

        return user;
    }

    private void saveReview(User admin, Advertisement advertisement, AdminReviewStatus status, String note) {

        Optional<AdminReview> foundReview = adminReviewRepository.findByAdvertisementId(advertisement.getId());

        if (foundReview.isPresent()) {
            AdminReview review = foundReview.get();
            review.setAdmin(admin);
            review.setStatus(status);
            review.setNote(note);
            review.setReviewedAt(LocalDateTime.now());
        } else {
            AdminReview review = new AdminReview(admin, advertisement, status, note, LocalDateTime.now());
            adminReviewRepository.save(review);
        }
    }

    private AdvertisementListResponse makeListResponse(Advertisement advertisement) {

        Integer id = advertisement.getId();
        String title = advertisement.getTitle();
        long price = advertisement.getPrice();
        String categoryName = advertisement.getCategory().getName();
        String cityName = advertisement.getCity().getName();
        String status = advertisement.getAdStatus().name();
        LocalDateTime createdAt = advertisement.getCreatedAt();

        String itemCondition = "USED";

        if (advertisement.getItemCondition() != null) {
            itemCondition = advertisement.getItemCondition().name();
        }

        List<AdImage> images = adImageRepository.findAllByAdvertisementId(id);

        String firstImageUrl = null;

        if (!images.isEmpty()) {
            firstImageUrl = images.get(0).getUrl();
        }

        AdvertisementListResponse response = new AdvertisementListResponse(id, title, price, categoryName, cityName, status, createdAt, firstImageUrl, itemCondition);

        return response;
    }
}