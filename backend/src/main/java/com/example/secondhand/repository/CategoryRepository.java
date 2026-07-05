package com.example.secondhand.repository;

import com.example.secondhand.entity.Category;
import com.example.secondhand.entity.CategoryStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

    Optional<Category> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);

    List<Category> findAllByCategoryStatus(CategoryStatus categoryStatus);
}
