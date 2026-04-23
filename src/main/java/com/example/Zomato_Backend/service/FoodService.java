package com.example.Zomato_Backend.service;

import java.util.List;

import com.example.Zomato_Backend.models.Category;
import com.example.Zomato_Backend.models.Food;
import com.example.Zomato_Backend.models.Restaurant;

public interface FoodService {
public Food createFood(CreateFoodRequest req, Category category, Restaurant restaurant);
void deleteFood(int foodId) throws Exception;
public List<Food> getRestaurantsFood(int restaurantId, boolean isveg, boolean isnonveg, boolean seasonal, String foodCategory);
public List<Food> searchFood(String keyword);
public Food findFoodById(int foodId) throws Exception;
public Food updateAvailabiltyStatus(int foodId) throws Exception;

}
