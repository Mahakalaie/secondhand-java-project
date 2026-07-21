package com.example.secondhand.repository;

import com.example.secondhand.entity.AdStatus;
import com.example.secondhand.entity.Advertisement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdvertisementRepository extends JpaRepository<Advertisement, Integer> {

    List<Advertisement> findAllByOwnerId(Integer ownerId);
    List<Advertisement> findAllByCategoryId(Integer categoryId);
    List<Advertisement> findAllByCityId(Integer cityId);
    List<Advertisement> findAllByAdStatus(AdStatus adStatus);
    List<Advertisement> findAllByAdStatusOrderByCreatedAtDesc(AdStatus adStatus);
    List<Advertisement> findAllByAdStatusOrderByPriceAsc(AdStatus adStatus);
    List<Advertisement> findAllByAdStatusOrderByPriceDesc(AdStatus adStatus);
    List<Advertisement> findAllByTitleContainingIgnoreCase(String title);
    List<Advertisement> findAllByOrderByCreatedAtDesc();
}