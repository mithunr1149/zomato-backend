package com.example.Zomato_Backend.service;

import java.util.List;

import com.example.Zomato_Backend.models.Category;

public interface CategoryService {
public Category createCategory(String name, int userId) throws Exception;
public List<Category> findCategoryByRestaurantId(int restuarantId) throws Exception;
public Category findCategoryById(int id) throws Exception;
}
