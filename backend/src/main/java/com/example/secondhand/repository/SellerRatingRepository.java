package com.example.secondhand.repository;

import com.example.secondhand.entity.SellerRating;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SellerRatingRepository extends JpaRepository<SellerRating, Integer> {

    Optional<SellerRating> findByBuyerIdAndAdvertisementId(Integer buyerId, Integer advertisementId);

    boolean existsByBuyerIdAndAdvertisementId(Integer buyerId, Integer advertisementId);

    List<SellerRating> findAllBySellerId(Integer sellerId);

    long countBySellerId(Integer sellerId);
}
