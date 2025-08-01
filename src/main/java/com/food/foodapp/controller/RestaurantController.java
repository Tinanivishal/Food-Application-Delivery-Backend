package com.food.foodapp.controller;

import com.food.foodapp.dto.*;
import com.food.foodapp.entity.Category;
import com.food.foodapp.entity.MenuItem;
import com.food.foodapp.service.RestaurantService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.List;

@CrossOrigin(origins = "*")
@Tag(name = "Restaurant", description = "Operations related to restaurants")
@RestController
@RequestMapping("/api/restaurant")
public class RestaurantController {
    @Autowired
    private RestaurantService restaurantService;

    @PostMapping("/createrestaurant")
    public String addrestaurant(@RequestBody CreateRestaurantDTO body){
        return restaurantService.register(body);
    }
    @PostMapping("/createmenu")
    public String addmenu(@RequestBody CreateMenuItemDTO body){
        return restaurantService.addmenu(body);
    }

    @GetMapping("/getmenu")
    public List<GetMenuDTO> getAllMenuItems() {
        return restaurantService.getMenu();
    }
    @PostMapping("/createCategory")
    public String createcategory(@RequestBody CreateCategory category){
        return restaurantService.savecategory(category);

    }
    // Option B: Using @PathVariable
    @GetMapping("/menu-items/by-category/{categoryName}")
    public List<MenuItemResponse> menuItemResponses(@PathVariable String categoryName) {
        return restaurantService.getMenuItemsByCategoryName(categoryName);
    }
    @GetMapping("/getcategory")
    public List<CreateCategory> getCategory() {
        return restaurantService.getCategories();
    }

// Call it like: GET /menu-items/by-category/Starters




}
