package com.food.foodapp.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String name;
    String imageurl;
    @JsonManagedReference
    @OneToMany(mappedBy = "category")
    private List<MenuItem> menuItems;
}
