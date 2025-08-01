package com.food.foodapp.repository;

import com.food.foodapp.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Menurepo extends JpaRepository<MenuItem , Long> {
    List<MenuItem> findByCategoryId(Long categoryId);

}
