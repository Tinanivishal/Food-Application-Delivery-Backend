package com.food.foodapp.dto;

import com.food.foodapp.entity.MenuItem;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateCategory {


    String name;
    String imageurl;

}
