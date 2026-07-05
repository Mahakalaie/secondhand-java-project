package com.example.secondhand.repository;

import com.example.secondhand.entity.AdImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdImageRepository extends JpaRepository<AdImage, Integer> {

    List<AdImage> findAllByAdvertisementId(Integer advertisementId);

    void deleteAllByAdvertisementId(Integer advertisementId);
}
