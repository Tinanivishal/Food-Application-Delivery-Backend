package com.food.foodapp.service;

import com.food.foodapp.dto.*;
import com.food.foodapp.entity.Category;
import com.food.foodapp.entity.MenuItem;
import com.food.foodapp.entity.Restaurant;
import com.food.foodapp.repository.Categoryrepo;
import com.food.foodapp.repository.Menurepo;
import com.food.foodapp.repository.RestaurantRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepo restaurantRepo;

    @Autowired
    private Menurepo menurepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private Categoryrepo categoryrepo;

    public String register(CreateRestaurantDTO dto){
        Restaurant restaurant = new Restaurant();
//        restaurant.setRestaurantName(dto.getRestaurantName());
//        restaurant.setDescription(dto.getDescription());
//        restaurant.setAddress(dto.getAddress());
////        restaurant.setCity(dto.getCity());
////        restaurant.setState(dto.getState());
////        restaurant.setZipCode(dto.getZipCode());
//        restaurant.setPhone(dto.getPhone());
//        restaurant.setEmail(dto.getEmail());
//        restaurant.setImageUrl(dto.getImageUrl());


        // Manually set LocalTime fields
        restaurant.setOpeningTime(LocalTime.of(
                dto.getOpeningTime().getHour(),
                dto.getOpeningTime().getMinute(),
                dto.getOpeningTime().getSecond()
        ));

        restaurant.setClosingTime(LocalTime.of(
                dto.getClosingTime().getHour(),
                dto.getClosingTime().getMinute(),
                dto.getClosingTime().getSecond()
        ));

        restaurantRepo.save(restaurant);
        return "Restaurant registered successfully";
    }


    public String addmenu(CreateMenuItemDTO body) {
        MenuItem menuItem = new MenuItem();
        menuItem.setName(body.getName());
        menuItem.setDescription(body.getDescription());
        menuItem.setPrice(body.getPrice());
        menuItem.setAvailable(body.isAvailable());

        // Fetch restaurant
        Restaurant restaurant = restaurantRepo.findById(body.getRestaurantId())
                .orElseThrow(() -> new RuntimeException("Restaurant not found with ID: " + body.getRestaurantId()));
        menuItem.setRestaurant(restaurant);

        // Fetch category
        Category category = categoryrepo.findById(body.getCategory())
                .orElseThrow(() -> new RuntimeException("Category not found with ID: " + body.getCategory()));
        menuItem.setCategory(category);

        menurepo.save(menuItem);
        return "Menu added successfully";
    }

    public List<GetMenuDTO> getMenu() {
        return menurepo.findAll().stream()
                .filter(menuItem -> menuItem.getRestaurant() != null) // skip null restaurants
                .map(menuItem -> new GetMenuDTO(
                        menuItem.getName(),
                        menuItem.getCategory(),
                        menuItem.getRestaurant().getId(),
                        menuItem.getRestaurant().getImageUrl()
                ))
                .collect(Collectors.toList());
    }
    public String savecategory(CreateCategory categoryDTO) {
        Category category = new Category();
        category.setName(categoryDTO.getName());
        category.setImageurl(categoryDTO.getImageurl());

        categoryrepo.save(category);
        return "Category added successfully";
    }
    public List<MenuItemResponse> getMenuItemsByCategoryName(String categoryName) {
        Category category = categoryrepo.findByName(categoryName);

        List<MenuItem> menuItems = menurepo.findByCategoryId(category.getId());

        return menuItems.stream().map(item -> {
            MenuItemResponse dto = new MenuItemResponse();
            dto.setName(item.getName());
            dto.setDescription(item.getDescription());
            dto.setPrice(item.getPrice());
            dto.setRestaurantName(item.getRestaurant().getRestaurantName());
            dto.setRestaurantImage(item.getRestaurant().getImageUrl());
            return dto;
        }).collect(Collectors.toList());
    }
    public List<CreateCategory> getCategories() {
        return categoryrepo.findAll().stream().map(
                cat -> new CreateCategory( cat.getName(), cat.getImageurl())
        ).collect(Collectors.toList());
    }



}
