package com.example.secondhand.repository;

import com.example.secondhand.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FavoriteRepository extends JpaRepository<Favorite, Integer> {
    Optional<Favorite> findByUserIdAndAdvertisementId(Integer userId, Integer advertisementId);

    boolean existsByUserIdAndAdvertisementId(Integer userId, Integer advertisementId);

    List<Favorite> findAllByUserIdOrderByIdDesc(Integer userId);

    void deleteByUserIdAndAdvertisementId(Integer userId, Integer advertisementId);
}
