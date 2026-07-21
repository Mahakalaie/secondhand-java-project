package com.example.secondhand.service;

import com.example.secondhand.dto.rating.SellerRatingRequest;
import com.example.secondhand.dto.rating.SellerRatingResponse;
import com.example.secondhand.dto.rating.SellerRatingSummaryResponse;
import com.example.secondhand.entity.AdStatus;
import com.example.secondhand.entity.Advertisement;
import com.example.secondhand.entity.SellerRating;
import com.example.secondhand.entity.User;
import com.example.secondhand.entity.UserRole;
import com.example.secondhand.entity.UserStatus;
import com.example.secondhand.exception.NotAllowedException;
import com.example.secondhand.exception.NotFoundException;
import com.example.secondhand.repository.AdvertisementRepository;
import com.example.secondhand.repository.ConversationRepository;
import com.example.secondhand.repository.SellerRatingRepository;
import com.example.secondhand.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SellerRatingService {

    private final SellerRatingRepository sellerRatingRepository;
    private final UserRepository userRepository;
    private final AdvertisementRepository advertisementRepository;
    private final ConversationRepository conversationRepository;

    public SellerRatingService(SellerRatingRepository sellerRatingRepository, UserRepository userRepository, AdvertisementRepository advertisementRepository, ConversationRepository conversationRepository) {
        this.sellerRatingRepository = sellerRatingRepository;
        this.userRepository = userRepository;
        this.advertisementRepository = advertisementRepository;
        this.conversationRepository = conversationRepository;
    }

    @Transactional
    public SellerRatingResponse createRating(SellerRatingRequest request, Integer buyerId) {

        Optional<User> foundBuyer = userRepository.findById(buyerId);

        if (foundBuyer.isEmpty()) {
            throw new NotFoundException("User not found");
        }

        User buyer = foundBuyer.get();

        if (buyer.getUserStatus() != UserStatus.ACTIVE) {
            throw new NotAllowedException("Account is not active");
        }

        if (buyer.getUserRole() == UserRole.ADMIN) {
            throw new NotAllowedException("Admins can't rate sellers");
        }

        if (request.getRate() < 1 || request.getRate() > 5) {
            throw new NotAllowedException("Rate must be between 1 and 5");
        }

        Optional<Advertisement> foundAdvertisement = advertisementRepository.findById(request.getAdvertisementId());

        if (foundAdvertisement.isEmpty()) {
            throw new NotFoundException("Advertisement not found");
        }

        Advertisement advertisement = foundAdvertisement.get();
        AdStatus adStatus = advertisement.getAdStatus();

        if (adStatus == AdStatus.PENDING || adStatus == AdStatus.REJECTED || adStatus == AdStatus.DELETED) {
            throw new NotAllowedException("You can't rate this advertisement");
        }

        User seller = advertisement.getOwner();

        if (seller.getId().equals(buyerId)) {
            throw new NotAllowedException("You can't rate your own advertisement");
        }

        if (seller.getUserStatus() != UserStatus.ACTIVE) {
            throw new NotAllowedException("Seller account is not active");
        }

        boolean hasConversation = conversationRepository.existsBySellerIdAndBuyerIdAndAdvertisementId(seller.getId(), buyerId, advertisement.getId());

        if (!hasConversation) {
            throw new NotAllowedException("You must have a conversation with the seller before rating");
        }

        if (sellerRatingRepository.existsByBuyerIdAndAdvertisementId(buyerId, advertisement.getId())) {
            throw new NotAllowedException("You already rated this advertisement");
        }

        String comment = request.getComment();

        if (comment != null) {
            comment = comment.trim();

            if (comment.isBlank()) {
                comment = null;
            }
        }

        SellerRating rating = new SellerRating(buyer, seller, advertisement, request.getRate(), comment);
        SellerRating savedRating = sellerRatingRepository.save(rating);

        return makeRatingResponse(savedRating);
    }

    @Transactional(readOnly = true)
    public List<SellerRatingResponse> getSellerRatings(Integer sellerId) {

        Optional<User> foundSeller = userRepository.findById(sellerId);

        if (foundSeller.isEmpty()) {
            throw new NotFoundException("Seller not found");
        }

        List<SellerRating> ratings = sellerRatingRepository.findAllBySellerId(sellerId);
        List<SellerRatingResponse> responses = new ArrayList<>();

        for (SellerRating rating : ratings) {
            SellerRatingResponse response = makeRatingResponse(rating);
            responses.add(response);
        }

        return responses;
    }

    @Transactional(readOnly = true)
    public SellerRatingSummaryResponse getSellerRatingSummary(Integer sellerId) {

        Optional<User> foundSeller = userRepository.findById(sellerId);

        if (foundSeller.isEmpty()) {
            throw new NotFoundException("Seller not found");
        }

        User seller = foundSeller.get();
        List<SellerRating> ratings = sellerRatingRepository.findAllBySellerId(sellerId);

        long ratingCount = ratings.size();
        double averageRate = 0;

        if (ratingCount > 0) {
            int sum = 0;

            for (SellerRating rating : ratings) {
                sum = sum + rating.getRate();
            }

            averageRate = (double) sum / ratingCount;
        }

        return new SellerRatingSummaryResponse(seller.getId(), seller.getUsername(), averageRate, ratingCount);
    }

    private SellerRatingResponse makeRatingResponse(SellerRating rating) {
        SellerRatingResponse response = new SellerRatingResponse(rating.getId(), rating.getAdvertisement().getId(), rating.getAdvertisement().getTitle(), rating.getBuyer().getId(), rating.getBuyer().getUsername(), rating.getSeller().getId(), rating.getSeller().getUsername(), rating.getRate(), rating.getComment());

        return response;
    }
}