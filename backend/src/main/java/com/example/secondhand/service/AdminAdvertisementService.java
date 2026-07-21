package com.example.secondhand.service;

import com.example.secondhand.dto.advertisement.AdvertisementAttributeRequest;
import com.example.secondhand.dto.advertisement.AdvertisementDetailsResponse;
import com.example.secondhand.dto.advertisement.AdvertisementListResponse;
import com.example.secondhand.entity.AdImage;
import com.example.secondhand.entity.AdStatus;
import com.example.secondhand.entity.AdminReview;
import com.example.secondhand.entity.AdminReviewStatus;
import com.example.secondhand.entity.Advertisement;
import com.example.secondhand.entity.AdvertisementAttribute;
import com.example.secondhand.entity.User;
import com.example.secondhand.entity.UserRole;
import com.example.secondhand.entity.UserStatus;
import com.example.secondhand.exception.NotAllowedException;
import com.example.secondhand.exception.NotFoundException;
import com.example.secondhand.repository.AdImageRepository;
import com.example.secondhand.repository.AdminReviewRepository;
import com.example.secondhand.repository.AdvertisementAttributeRepository;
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
    private final AdvertisementAttributeRepository advertisementAttributeRepository;
    private final AdminReviewRepository adminReviewRepository;

    public AdminAdvertisementService(AdvertisementRepository advertisementRepository, UserRepository userRepository, AdImageRepository adImageRepository, AdvertisementAttributeRepository advertisementAttributeRepository, AdminReviewRepository adminReviewRepository) {
        this.advertisementRepository = advertisementRepository;
        this.userRepository = userRepository;
        this.adImageRepository = adImageRepository;
        this.advertisementAttributeRepository = advertisementAttributeRepository;
        this.adminReviewRepository = adminReviewRepository;
    }

    @Transactional(readOnly = true)
    public List<AdvertisementListResponse> getPendingAdvertisements(Integer adminId) {
        checkAdmin(adminId);

        List<Advertisement> advertisements = advertisementRepository.findAllByAdStatusOrderByCreatedAtDesc(AdStatus.PENDING);

        return makeListResponses(advertisements);
    }

    @Transactional(readOnly = true)
    public List<AdvertisementListResponse> getAllAdvertisements(Integer adminId) {
        checkAdmin(adminId);

        List<Advertisement> advertisements = advertisementRepository.findAllByOrderByCreatedAtDesc();

        return makeListResponses(advertisements);
    }

    @Transactional(readOnly = true)
    public AdvertisementDetailsResponse getAdvertisementDetails(Integer advertisementId, Integer adminId) {
        checkAdmin(adminId);

        Advertisement advertisement = getAdvertisement(advertisementId);

        return makeDetailsResponse(advertisement);
    }

    @Transactional
    public void approveAdvertisement(Integer advertisementId, Integer adminId, String note) {
        User admin = checkAdmin(adminId);
        Advertisement advertisement = getAdvertisement(advertisementId);

        if (advertisement.getAdStatus() != AdStatus.PENDING) {
            throw new NotAllowedException("Only pending advertisements can be approved");
        }

        advertisement.setAdStatus(AdStatus.ACTIVE);
        saveReview(admin, advertisement, AdminReviewStatus.APPROVED, note);
    }

    @Transactional
    public void rejectAdvertisement(Integer advertisementId, Integer adminId, String note) {
        User admin = checkAdmin(adminId);
        Advertisement advertisement = getAdvertisement(advertisementId);

        if (advertisement.getAdStatus() != AdStatus.PENDING) {
            throw new NotAllowedException("Only pending advertisements can be rejected");
        }

        advertisement.setAdStatus(AdStatus.REJECTED);
        saveReview(admin, advertisement, AdminReviewStatus.REJECTED, note);
    }

    @Transactional
    public void deleteAdvertisement(Integer advertisementId, Integer adminId, String note) {
        User admin = checkAdmin(adminId);
        Advertisement advertisement = getAdvertisement(advertisementId);

        if (advertisement.getAdStatus() == AdStatus.DELETED) {
            throw new NotAllowedException("Advertisement is already deleted");
        }

        advertisement.setAdStatus(AdStatus.DELETED);
        saveReview(admin, advertisement, AdminReviewStatus.DELETED, note);
    }

    private Advertisement getAdvertisement(Integer advertisementId) {
        Optional<Advertisement> foundAdvertisement = advertisementRepository.findById(advertisementId);

        if (foundAdvertisement.isEmpty()) {
            throw new NotFoundException("Advertisement not found");
        }

        return foundAdvertisement.get();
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
        String finalNote = note;

        if (finalNote != null) {
            finalNote = finalNote.trim();

            if (finalNote.isBlank()) {
                finalNote = null;
            }
        }

        Optional<AdminReview> foundReview = adminReviewRepository.findByAdvertisementId(advertisement.getId());

        if (foundReview.isPresent()) {
            AdminReview review = foundReview.get();
            review.setAdmin(admin);
            review.setStatus(status);
            review.setNote(finalNote);
            review.setReviewedAt(LocalDateTime.now());
        } else {
            AdminReview review = new AdminReview(admin, advertisement, status, finalNote, LocalDateTime.now());
            adminReviewRepository.save(review);
        }
    }

    private List<AdvertisementListResponse> makeListResponses(List<Advertisement> advertisements) {
        List<AdvertisementListResponse> responses = new ArrayList<>();

        for (Advertisement advertisement : advertisements) {
            responses.add(makeListResponse(advertisement));
        }

        return responses;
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

        return new AdvertisementListResponse(id, title, price, categoryName, cityName, status, createdAt, firstImageUrl, itemCondition);
    }

    private AdvertisementDetailsResponse makeDetailsResponse(Advertisement advertisement) {
        Integer id = advertisement.getId();
        String title = advertisement.getTitle();
        String description = advertisement.getDescription();
        long price = advertisement.getPrice();
        String categoryName = advertisement.getCategory().getName();
        String cityName = advertisement.getCity().getName();
        String status = advertisement.getAdStatus().name();
        LocalDateTime createdAt = advertisement.getCreatedAt();
        String sellerUsername = advertisement.getOwner().getUsername();
        Integer sellerId = advertisement.getOwner().getId();
        String itemCondition = "USED";

        if (advertisement.getItemCondition() != null) {
            itemCondition = advertisement.getItemCondition().name();
        }

        List<AdImage> images = adImageRepository.findAllByAdvertisementId(id);
        List<String> imageUrls = new ArrayList<>();

        for (AdImage image : images) {
            imageUrls.add(image.getUrl());
        }

        List<AdvertisementAttribute> attributes = advertisementAttributeRepository.findAllByAdvertisementId(id);
        List<AdvertisementAttributeRequest> attributeResponses = new ArrayList<>();

        for (AdvertisementAttribute attribute : attributes) {
            AdvertisementAttributeRequest response = new AdvertisementAttributeRequest(attribute.getAttributeName(), attribute.getAttributeValue());
            attributeResponses.add(response);
        }

        return new AdvertisementDetailsResponse(id, title, description, price, categoryName, cityName, status, createdAt, sellerUsername, sellerId, itemCondition, imageUrls, attributeResponses);
    }
}