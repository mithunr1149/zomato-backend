package com.example.Zomato_Backend.service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Zomato_Backend.models.Category;
import com.example.Zomato_Backend.models.Food;
import com.example.Zomato_Backend.models.Restaurant;
import com.example.Zomato_Backend.repository.FoodRepository;

@Service // Add the Service annotation
public class FoodServiceImplementation implements FoodService { // <-- Implement new interface

	@Autowired
	private FoodRepository foodRepository;

	@Override
	public Food createFood(CreateFoodRequest req, Category category, Restaurant restaurant) {
	    Food food = new Food();
	    food.setFoodCategory(category);
	    food.setRestaurant(restaurant);
	    food.setDescription(req.getDescription());
	    food.setImages(req.getImages());
	    food.setName(req.getName());
	    food.setPrice((int) req.getPrice());
	    food.setIngredients(req.getIngredients());
	    food.setSeasonal(req.isSeasonal());
	    food.setVegetarian(req.isVegetarian());

	    Food savedFood = foodRepository.save(food);
	    restaurant.getFoods().add(savedFood);
	    return savedFood;
	}


	@Override
	public void deleteFood(int foodId) throws Exception {
		Food food = findFoodById(foodId); // Find it first
		
		// Optional: Clear relationships if needed, e.g., from the restaurant's list
        // food.getRestaurant().getFoods().remove(food);
		
		foodRepository.delete(food);
	}

	@Override
	public List<Food> getRestaurantsFood(int restaurantId, 
										 boolean isveg, 
										 boolean isnonveg, 
										 boolean seasonal,
										 String foodCategory) {
		
		List<Food> foods = foodRepository.findByRestaurantId(restaurantId);

		Stream<Food> stream = foods.stream();

		if (isveg && !isnonveg) {
			stream = stream.filter(food -> food.isVegetarian() == true);
		}
		if (!isveg && isnonveg) {
			stream = stream.filter(food -> food.isVegetarian() == false);
		}

		if (seasonal) {
			stream = stream.filter(food -> food.isSeasonal() == true);
		}

		if (foodCategory != null && !foodCategory.isEmpty()) {
			stream = stream.filter(food -> {
				if (food.getFoodCategory() != null) {
					return food.getFoodCategory().getName().equalsIgnoreCase(foodCategory);
				}
				return false;
			});
		}

		return stream.collect(Collectors.toList());
	}

	@Override
	public List<Food> searchFood(String keyword) {
		return foodRepository.searchFood(keyword);
	}

	@Override
	public Food findFoodById(int foodId) throws Exception {
		Optional<Food> opt = foodRepository.findById(foodId);
		
		if(opt.isEmpty()) {
			throw new Exception("Food not found with id " + foodId);
		}
		return opt.get();
	}

	@Override
	public Food updateAvailabiltyStatus(int foodId) throws Exception {
		Food food = findFoodById(foodId);
		food.setAvailable(!food.isAvailable()); 
		return foodRepository.save(food);
	}
}