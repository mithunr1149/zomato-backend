package com.example.Zomato_Backend.service;

import java.util.List;

import com.example.Zomato_Backend.models.IngredientCategory;
import com.example.Zomato_Backend.models.IngredientsItem;

public interface IngredientService {

	public IngredientCategory createIngredientCategory(String name, int restaurantId) throws Exception;

	public IngredientCategory findIngredientCategoryById(int id) throws Exception;

	public List<IngredientCategory> findIngredientCategoryByRestaurantId(int id) throws Exception;

	public IngredientsItem createIngredientItem(int restaurantId, String ingredientName, int categoryId) throws Exception;

	public List<IngredientsItem> findRestaurantsIngredients(int id);

	public IngredientsItem updateStock(int id) throws Exception;
}