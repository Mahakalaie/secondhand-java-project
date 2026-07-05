package com.example.secondhand.repository;

import com.example.secondhand.entity.AdminReview;
import com.example.secondhand.entity.AdminReviewStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AdminReviewRepository extends JpaRepository<AdminReview, Integer> {

    Optional<AdminReview> findByAdvertisementId(Integer advertisementId);

    List<AdminReview> findAllByAdminId(Integer adminId);

    List<AdminReview> findAllByStatus(AdminReviewStatus status);
}
