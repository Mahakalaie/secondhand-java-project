package com.example.secondhand.service;

import com.example.secondhand.dto.admin.AdminCategoryRequest;
import com.example.secondhand.dto.admin.AdminCategoryResponse;
import com.example.secondhand.entity.Category;
import com.example.secondhand.entity.CategoryStatus;
import com.example.secondhand.entity.User;
import com.example.secondhand.entity.UserRole;
import com.example.secondhand.entity.UserStatus;
import com.example.secondhand.exception.AlreadyExistsException;
import com.example.secondhand.exception.NotAllowedException;
import com.example.secondhand.exception.NotFoundException;
import com.example.secondhand.repository.CategoryRepository;
import com.example.secondhand.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminCategoryService {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public AdminCategoryService(CategoryRepository categoryRepository, UserRepository userRepository) {
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<AdminCategoryResponse> getAllCategories(Integer adminId) {
        checkAdmin(adminId);

        List<Category> categories = categoryRepository.findAll();
        List<AdminCategoryResponse> responses = new ArrayList<>();

        for (Category category : categories) {
            responses.add(makeCategoryResponse(category));
        }

        return responses;
    }

    @Transactional
    public AdminCategoryResponse createCategory(AdminCategoryRequest request, Integer adminId) {
        checkAdmin(adminId);

        String name = request.getName().trim();

        if (categoryRepository.existsByNameIgnoreCase(name)) {
            throw new AlreadyExistsException("Category already exists");
        }

        Category category = new Category(name);
        Category savedCategory = categoryRepository.save(category);

        return makeCategoryResponse(savedCategory);
    }

    @Transactional
    public void updateCategory(Integer categoryId, AdminCategoryRequest request, Integer adminId) {
        checkAdmin(adminId);

        Category category = getCategory(categoryId);
        String name = request.getName().trim();
        Optional<Category> foundCategoryByName = categoryRepository.findByNameIgnoreCase(name);

        if (foundCategoryByName.isPresent() && !foundCategoryByName.get().getId().equals(categoryId)) {
            throw new AlreadyExistsException("Category already exists");
        }

        category.setName(name);
    }

    @Transactional
    public void deleteCategory(Integer categoryId, Integer adminId) {
        checkAdmin(adminId);

        Category category = getCategory(categoryId);

        if (category.getCategoryStatus() == CategoryStatus.INACTIVE) {
            throw new NotAllowedException("Category is already inactive");
        }

        category.setCategoryStatus(CategoryStatus.INACTIVE);
    }

    @Transactional
    public void activateCategory(Integer categoryId, Integer adminId) {
        checkAdmin(adminId);

        Category category = getCategory(categoryId);

        if (category.getCategoryStatus() == CategoryStatus.ACTIVE) {
            throw new NotAllowedException("Category is already active");
        }

        category.setCategoryStatus(CategoryStatus.ACTIVE);
    }

    private Category getCategory(Integer categoryId) {
        Optional<Category> foundCategory = categoryRepository.findById(categoryId);

        if (foundCategory.isEmpty()) {
            throw new NotFoundException("Category not found");
        }

        return foundCategory.get();
    }

    private User checkAdmin(Integer adminId) {
        Optional<User> foundUser = userRepository.findById(adminId);

        if (foundUser.isEmpty()) {
            throw new NotFoundException("User not found");
        }

        User user = foundUser.get();

        if (user.getUserStatus() != UserStatus.ACTIVE) {
            throw new NotAllowedException("Account is not active");
        }

        if (user.getUserRole() != UserRole.ADMIN) {
            throw new NotAllowedException("Only admins can do this action");
        }

        return user;
    }

    private AdminCategoryResponse makeCategoryResponse(Category category) {
        return new AdminCategoryResponse(category.getId(), category.getName(), category.getCategoryStatus().name());
    }
}