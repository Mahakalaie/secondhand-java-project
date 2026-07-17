package com.example.secondhand.repository;

import com.example.secondhand.entity.AdvertisementAttribute;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdvertisementAttributeRepository extends JpaRepository<AdvertisementAttribute, Integer> {

    List<AdvertisementAttribute> findAllByAdvertisementId(Integer advertisementId);

    void deleteAllByAdvertisementId(Integer advertisementId);
}