package com.example.secondhand.service;

import com.example.secondhand.dto.advertisement.*;
import com.example.secondhand.entity.*;
import com.example.secondhand.exception.NotAllowedException;
import com.example.secondhand.exception.NotFoundException;
import com.example.secondhand.repository.AdImageRepository;
import com.example.secondhand.repository.AdvertisementAttributeRepository;
import com.example.secondhand.repository.AdvertisementRepository;
import com.example.secondhand.repository.CategoryRepository;
import com.example.secondhand.repository.CityRepository;
import com.example.secondhand.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdvertisementService {

    private final AdvertisementRepository advertisementRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final CityRepository cityRepository;
    private final AdImageRepository adImageRepository;
    private final AdvertisementAttributeRepository advertisementAttributeRepository;

    public AdvertisementService(AdvertisementRepository advertisementRepository, UserRepository userRepository, CategoryRepository categoryRepository, CityRepository cityRepository, AdImageRepository adImageRepository, AdvertisementAttributeRepository advertisementAttributeRepository) {
        this.advertisementRepository = advertisementRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.cityRepository = cityRepository;
        this.adImageRepository = adImageRepository;
        this.advertisementAttributeRepository = advertisementAttributeRepository;
    }

    @Transactional
    public AdvertisementCreatedResponse create(AdvertisementCreateRequest request, Integer userId) {
        User user = getActiveUser(userId);

        if (UserRole.ADMIN == user.getUserRole()) {
            throw new NotAllowedException("Admins can't create advertisements");
        }

        Optional<Category> foundCategory = categoryRepository.findById(request.getCategoryId());

        if (foundCategory.isEmpty()) {
            throw new NotFoundException("Category not found");
        }

        Category category = foundCategory.get();

        if (CategoryStatus.ACTIVE != category.getCategoryStatus()) {
            throw new NotAllowedException("Category is not active");
        }

        Optional<City> foundCity = cityRepository.findById(request.getCityId());

        if (foundCity.isEmpty()) {
            throw new NotFoundException("City not found");
        }

        City city = foundCity.get();

        ItemCondition itemCondition = request.getItemCondition();

        if (itemCondition == null) {
            itemCondition = ItemCondition.USED;
        }

        Advertisement advertisement = new Advertisement(request.getTitle(), request.getDescription(), request.getPrice(), itemCondition, user, category, city);

        Advertisement savedAd = advertisementRepository.save(advertisement);

        saveAttributes(savedAd, request.getAttributes());

        return new AdvertisementCreatedResponse(savedAd.getId(), category.getId());
    }

    @Transactional(readOnly = true)
    public List<AdvertisementListResponse> getActiveAdvertisements() {
        List<Advertisement> advertisements = advertisementRepository.findAllByAdStatusOrderByCreatedAtDesc(AdStatus.ACTIVE);

        return makeAdvertisementListResponses(advertisements);
    }

    @Transactional(readOnly = true)
    public List<AdvertisementListResponse> getMyAdvertisements(Integer userId) {
        getActiveUser(userId);

        List<Advertisement> advertisements = advertisementRepository.findAllByOwnerId(userId);

        return makeAdvertisementListResponses(advertisements);
    }

    @Transactional(readOnly = true)
    public AdvertisementDetailsResponse getMyAdvertisementDetails(Integer advertisementId, Integer userId) {
        getActiveUser(userId);

        Optional<Advertisement> foundAdvertisement = advertisementRepository.findById(advertisementId);

        if (foundAdvertisement.isEmpty()) {
            throw new NotFoundException("Advertisement not found");
        }

        Advertisement advertisement = foundAdvertisement.get();

        if (!advertisement.getOwner().getId().equals(userId)) {
            throw new NotAllowedException("You can't view this advertisement because you don't own it");
        }

        return makeAdvertisementDetailsResponse(advertisement);
    }

    @Transactional(readOnly = true)
    public List<AdvertisementListResponse> searchAdvertisements(String keyword, Integer categoryId, Integer cityId, Long minPrice, Long maxPrice, ItemCondition itemCondition, String sort) {
        List<Advertisement> advertisements;

        if (sort != null && sort.equals("price_asc")) {
            advertisements = advertisementRepository.findAllByAdStatusOrderByPriceAsc(AdStatus.ACTIVE);
        } else if (sort != null && sort.equals("price_desc")) {
            advertisements = advertisementRepository.findAllByAdStatusOrderByPriceDesc(AdStatus.ACTIVE);
        } else {
            advertisements = advertisementRepository.findAllByAdStatusOrderByCreatedAtDesc(AdStatus.ACTIVE);
        }

        List<AdvertisementListResponse> responses = new ArrayList<>();

        for (Advertisement advertisement : advertisements) {
            if (keyword != null && !keyword.isBlank()) {
                String keywordLower = keyword.toLowerCase();
                String titleLower = advertisement.getTitle().toLowerCase();
                String descriptionLower = advertisement.getDescription().toLowerCase();

                if (!titleLower.contains(keywordLower) && !descriptionLower.contains(keywordLower)) {
                    continue;
                }
            }

            if (categoryId != null && !advertisement.getCategory().getId().equals(categoryId)) {
                continue;
            }

            if (cityId != null && !advertisement.getCity().getId().equals(cityId)) {
                continue;
            }

            if (minPrice != null && advertisement.getPrice() < minPrice) {
                continue;
            }

            if (maxPrice != null && advertisement.getPrice() > maxPrice) {
                continue;
            }

            ItemCondition currentItemCondition = advertisement.getItemCondition();

            if (currentItemCondition == null) {
                currentItemCondition = ItemCondition.USED;
            }

            if (itemCondition != null && currentItemCondition != itemCondition) {
                continue;
            }

            responses.add(makeAdvertisementListResponse(advertisement));
        }

        return responses;
    }

    @Transactional(readOnly = true)
    public AdvertisementDetailsResponse getAdvertisementDetails(Integer advertisementId) {
        Optional<Advertisement> foundAdvertisement = advertisementRepository.findById(advertisementId);

        if (foundAdvertisement.isEmpty()) {
            throw new NotFoundException("Advertisement not found");
        }

        Advertisement advertisement = foundAdvertisement.get();

        if (advertisement.getAdStatus() != AdStatus.ACTIVE) {
            throw new NotFoundException("Advertisement not found");
        }

        return makeAdvertisementDetailsResponse(advertisement);
    }

    @Transactional
    public void update(AdvertisementUpdateRequest request, Integer adId, Integer userId) {
        getActiveUser(userId);

        Optional<Advertisement> foundAdvertisement = advertisementRepository.findById(adId);

        if (foundAdvertisement.isEmpty()) {
            throw new NotFoundException("Advertisement not found");
        }

        Advertisement advertisement = foundAdvertisement.get();

        if (!advertisement.getOwner().getId().equals(userId)) {
            throw new NotAllowedException("You can't edit this advertisement because you don't own it");
        }

        AdStatus adStatus = advertisement.getAdStatus();

        if (AdStatus.REJECTED == adStatus) {
            throw new NotAllowedException("You can't edit a rejected advertisement");
        }

        if (AdStatus.DELETED == adStatus) {
            throw new NotAllowedException("You can't edit a deleted advertisement");
        }

        if (AdStatus.SOLD == adStatus) {
            throw new NotAllowedException("You can't edit a sold advertisement");
        }

        if (request.getTitle() != null) {
            advertisement.setTitle(request.getTitle());
        }

        if (request.getDescription() != null) {
            advertisement.setDescription(request.getDescription());
        }

        if (request.getPrice() != null) {
            advertisement.setPrice(request.getPrice().longValue());
        }

        if (request.getCityId() != null) {
            Optional<City> foundCity = cityRepository.findById(request.getCityId());

            if (foundCity.isEmpty()) {
                throw new NotFoundException("City not found");
            }

            advertisement.setCity(foundCity.get());
        }

        if (request.getItemCondition() != null) {
            advertisement.setItemCondition(request.getItemCondition());
        }

        if (request.getAttributes() != null) {
            advertisementAttributeRepository.deleteAllByAdvertisementId(adId);
            saveAttributes(advertisement, request.getAttributes());
        }
    }

    @Transactional
    public void softDelete(Integer adId, Integer userId) {
        getActiveUser(userId);

        Optional<Advertisement> foundAdvertisement = advertisementRepository.findById(adId);

        if (foundAdvertisement.isEmpty()) {
            throw new NotFoundException("Advertisement not found");
        }

        Advertisement advertisement = foundAdvertisement.get();

        if (!advertisement.getOwner().getId().equals(userId)) {
            throw new NotAllowedException("You can't delete this advertisement because you don't own it");
        }

        AdStatus adStatus = advertisement.getAdStatus();

        if (AdStatus.DELETED == adStatus) {
            throw new NotAllowedException("This advertisement is already deleted");
        }

        if (AdStatus.SOLD == adStatus) {
            throw new NotAllowedException("You can't delete a sold advertisement");
        }

        advertisement.setAdStatus(AdStatus.DELETED);
    }

    @Transactional
    public void markAsSold(Integer adId, Integer userId) {
        getActiveUser(userId);

        Optional<Advertisement> foundAdvertisement = advertisementRepository.findById(adId);

        if (foundAdvertisement.isEmpty()) {
            throw new NotFoundException("Advertisement not found");
        }

        Advertisement advertisement = foundAdvertisement.get();

        if (!advertisement.getOwner().getId().equals(userId)) {
            throw new NotAllowedException("You can't mark this advertisement as sold because you don't own it");
        }

        AdStatus adStatus = advertisement.getAdStatus();

        if (AdStatus.DELETED == adStatus) {
            throw new NotAllowedException("You can't mark a deleted advertisement as sold");
        }

        if (AdStatus.REJECTED == adStatus) {
            throw new NotAllowedException("You can't mark a rejected advertisement as sold");
        }

        if (AdStatus.SOLD == adStatus) {
            throw new NotAllowedException("This advertisement is already marked as sold");
        }

        if (AdStatus.PENDING == adStatus) {
            throw new NotAllowedException("You can't mark a pending advertisement as sold");
        }

        advertisement.setAdStatus(AdStatus.SOLD);
    }

    private User getActiveUser(Integer userId) {
        Optional<User> foundUser = userRepository.findById(userId);

        if (foundUser.isEmpty()) {
            throw new NotFoundException("User not found");
        }

        User user = foundUser.get();

        if (UserStatus.ACTIVE != user.getUserStatus()) {
            throw new NotAllowedException("Account is not active");
        }

        return user;
    }

    private List<AdvertisementListResponse> makeAdvertisementListResponses(List<Advertisement> advertisements) {
        List<AdvertisementListResponse> responses = new ArrayList<>();

        for (Advertisement advertisement : advertisements) {
            responses.add(makeAdvertisementListResponse(advertisement));
        }

        return responses;
    }

    private AdvertisementListResponse makeAdvertisementListResponse(Advertisement advertisement) {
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

    private AdvertisementDetailsResponse makeAdvertisementDetailsResponse(Advertisement advertisement) {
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
            AdvertisementAttributeRequest attributeResponse = new AdvertisementAttributeRequest(attribute.getAttributeName(), attribute.getAttributeValue());

            attributeResponses.add(attributeResponse);
        }

        return new AdvertisementDetailsResponse(id, title, description, price, categoryName, cityName, status, createdAt, sellerUsername, sellerId, itemCondition, imageUrls, attributeResponses);
    }

    private void saveAttributes(Advertisement advertisement, List<AdvertisementAttributeRequest> attributes) {
        if (attributes == null) {
            return;
        }

        for (AdvertisementAttributeRequest attributeRequest : attributes) {
            if (attributeRequest == null) {
                continue;
            }

            String attributeName = attributeRequest.getAttributeName();
            String attributeValue = attributeRequest.getAttributeValue();

            if (attributeName == null || attributeName.isBlank()) {
                throw new NotAllowedException("Attribute name can't be empty");
            }

            if (attributeValue == null || attributeValue.isBlank()) {
                throw new NotAllowedException("Attribute value can't be empty");
            }

            AdvertisementAttribute attribute = new AdvertisementAttribute(advertisement, attributeName.trim(), attributeValue.trim());

            advertisementAttributeRepository.save(attribute);
        }
    }
}