package com.example.Zomato_Backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Zomato_Backend.models.Category;
import com.example.Zomato_Backend.models.Restaurant;
import com.example.Zomato_Backend.repository.CategoryRepository;
@Service
public class CategoryServiceImplementation implements CategoryService{
	
	@Autowired
	private RestaurantService restaurantService;
	@Autowired
	private CategoryRepository categoryRepository;
	
	

	@Override
	public Category createCategory(String name, int userId) throws Exception {
		Restaurant restaurant=restaurantService.findRestaurantByUserId(userId);
		Category category=new Category();
		category.setName(name);
		category.setRestaurant(restaurant);
		return categoryRepository.save(category);
	}

	@Override
	public List<Category> findCategoryByRestaurantId(int id) throws Exception {
		Restaurant restaurant=restaurantService.findRestaurantByUserId(id);
		return categoryRepository.findByRestaurantId(restaurant.getId());
	}

	@Override
	public Category findCategoryById(int id) throws Exception {
	Optional<Category>optionalCategory = categoryRepository.findById(id);
	if(optionalCategory.isEmpty()) {
		throw new Exception("Category Not Found");
	}
	return optionalCategory.get();
	}
}
