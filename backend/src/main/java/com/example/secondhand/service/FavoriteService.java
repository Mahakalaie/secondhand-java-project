package com.example.secondhand.service;

import com.example.secondhand.dto.favorite.FavoriteRequest;
import com.example.secondhand.entity.*;
import com.example.secondhand.exception.AlreadyExistsException;
import com.example.secondhand.exception.NotAllowedException;
import com.example.secondhand.exception.NotFoundException;
import com.example.secondhand.repository.AdvertisementRepository;
import com.example.secondhand.repository.FavoriteRepository;
import com.example.secondhand.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final AdvertisementRepository advertisementRepository;

    public FavoriteService(FavoriteRepository favoriteRepository, UserRepository userRepository,
                           AdvertisementRepository advertisementRepository) {
        this.favoriteRepository = favoriteRepository;
        this.userRepository = userRepository;
        this.advertisementRepository = advertisementRepository;
    }

    @Transactional
    public void addFavorite(FavoriteRequest request, Integer userId) {

        Optional<User> foundUser = userRepository.findById(userId);

        if (foundUser.isEmpty()) {
            throw new NotFoundException("User not found");
        }

        User user = foundUser.get();

        if (UserStatus.ACTIVE != user.getUserStatus()) {
            throw new NotAllowedException("Can't add to favorites because your account is not active");
        }

        if (UserRole.ADMIN == user.getUserRole()) {
            throw new NotAllowedException("Admins are not allowed to add advertisements to favorites");
        }

        Optional<Advertisement> foundAdvertisement = advertisementRepository.findById(request.getAdvertisementId());

        if(foundAdvertisement.isEmpty()) {
            throw new NotFoundException("Advertisement not found");
        }

        Advertisement advertisement = foundAdvertisement.get();

        if (AdStatus.ACTIVE != advertisement.getAdStatus()) {
            throw new NotAllowedException("You can only add active advertisements to your favorites");
        }

        if (advertisement.getOwner().getId().equals(userId)) {
            throw new NotAllowedException("You can't add your own advertisement to your favorites");
        }

        if (favoriteRepository.existsByUserIdAndAdvertisementId(userId, request.getAdvertisementId())) {
            throw new AlreadyExistsException("This advertisement is already in your favorites");
        }

        Favorite favorite = new Favorite(user, advertisement);
        favoriteRepository.save(favorite);
    }

    @Transactional
    public void removeFavorite(Integer advertisementId, Integer userId) {

        Optional<User> foundUser = userRepository.findById(userId);

        if (foundUser.isEmpty()) {
            throw new NotFoundException("User not found");
        }

        User user = foundUser.get();

        if (UserStatus.ACTIVE != user.getUserStatus()) {
            throw new NotAllowedException("Can't remove from favorites because your account is not active");
        }

        if (!favoriteRepository.existsByUserIdAndAdvertisementId(userId, advertisementId)) {
            throw new NotFoundException("This advertisement is not in your favorites list");
        }

        favoriteRepository.deleteByUserIdAndAdvertisementId(userId, advertisementId);
    }
}
