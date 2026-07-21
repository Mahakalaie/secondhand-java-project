package com.example.secondhand.config;

import com.example.secondhand.entity.Category;
import com.example.secondhand.entity.City;
import com.example.secondhand.entity.User;
import com.example.secondhand.entity.UserRole;
import com.example.secondhand.repository.CategoryRepository;
import com.example.secondhand.repository.CityRepository;
import com.example.secondhand.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CityRepository cityRepository;
    private final CategoryRepository categoryRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, CityRepository cityRepository, CategoryRepository categoryRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.cityRepository = cityRepository;
        this.categoryRepository = categoryRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        createAdmin();
        createCities();
        createCategories();
    }

    private void createAdmin() {
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User("System Admin", "admin", passwordEncoder.encode("admin123"), "09000000000", "admin@example.com");
            admin.setUserRole(UserRole.ADMIN);
            userRepository.save(admin);
            System.out.println("Admin user created");
        }
    }

    private void createCities() {
        String[] cities = {"Tehran", "Mashhad", "Isfahan", "Shiraz", "Tabriz", "Karaj"};

        for (String cityName : cities) {
            if (!cityRepository.existsByNameIgnoreCase(cityName)) {
                City city = new City(cityName);
                cityRepository.save(city);
            }
        }

        System.out.println("Cities checked");
    }

    private void createCategories() {
        String[] categories = {"Electronics", "Home", "Clothing", "Books", "Sports", "Vehicles"};

        for (String categoryName : categories) {
            if (!categoryRepository.existsByNameIgnoreCase(categoryName)) {
                Category category = new Category(categoryName);
                categoryRepository.save(category);
            }
        }

        System.out.println("Categories checked");
    }
}