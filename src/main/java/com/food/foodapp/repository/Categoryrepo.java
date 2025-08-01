package com.food.foodapp.repository;

import com.food.foodapp.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Categoryrepo extends JpaRepository<Category, Long> {
    Category findByName(String name);
}
