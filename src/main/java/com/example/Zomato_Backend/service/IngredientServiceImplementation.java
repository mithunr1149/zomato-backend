package com.example.Zomato_Backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Zomato_Backend.models.IngredientCategory;
import com.example.Zomato_Backend.models.IngredientsItem;
import com.example.Zomato_Backend.models.Restaurant;
import com.example.Zomato_Backend.repository.IngredientCategoryRepository;
import com.example.Zomato_Backend.repository.IngredientitemRepository;
@Service
public class IngredientServiceImplementation implements IngredientService{
	
	private IngredientCategoryRepository  ingredientCategoryRepository;
	private IngredientitemRepository ingredientItemRepository;
	private RestaurantService restaurantService;

	@Override
	public IngredientCategory createIngredientCategory(String name, int restaurantId) throws Exception {
		
		Restaurant restaurant=restaurantService.findRestaurantById(restaurantId);
		
		IngredientCategory category=new IngredientCategory();
		category.setRestaurant(restaurant);
		category.setName(name);
		
		return ingredientCategoryRepository.save(category);
		
	}

	@Override
	public IngredientCategory findIngredientCategoryById(int id) throws Exception {
		Optional<IngredientCategory> opt=ingredientCategoryRepository.findById(id);
		
		if(opt.isEmpty()) {
			throw new Exception("ingredient category not found");
		}
		
		return opt.get();
	}

	@Override
	public List<IngredientCategory> findIngredientCategoryByRestaurantId(int id) throws Exception {
		restaurantService.findRestaurantById(id);
		return ingredientCategoryRepository.findByRestaurantId(id);
	}

	@Override
	public IngredientsItem createIngredientItem(int restaurantId, String ingredientName, int categoryId) throws Exception {
		
		Restaurant restaurant=restaurantService.findRestaurantById(restaurantId);
		IngredientCategory category=findIngredientCategoryById(categoryId);
		
		IngredientsItem item=new IngredientsItem();
		item.setName(ingredientName);
		item.setRestaurant(restaurant);
		item.setCategory(category);
		
		IngredientsItem ingredient=ingredientItemRepository.save(item);
		category.getIngredients().add(ingredient);
		
		return ingredient;
		
	}

	@Override
	public List<IngredientsItem> findRestaurantsIngredients(int restaurantId) {
	
		return ingredientItemRepository.findByRestaurantId(restaurantId);
	}

	@Override
	public IngredientsItem updateStock(int id) throws Exception {
		Optional<IngredientsItem> optionalIngredientsItem=ingredientItemRepository.findById(id);
		
		if(optionalIngredientsItem.isEmpty()) {
			throw new Exception("ingredient not found");
		}
		
		IngredientsItem ingredientsItem=optionalIngredientsItem.get();
		ingredientsItem.setInStock(!ingredientsItem.isInStock());
		return ingredientItemRepository.save(ingredientsItem);
	}
}
