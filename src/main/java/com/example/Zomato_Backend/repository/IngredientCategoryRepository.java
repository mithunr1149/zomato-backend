package com.example.Zomato_Backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Zomato_Backend.models.IngredientCategory;

public interface IngredientCategoryRepository extends JpaRepository<IngredientCategory, Integer>{
	List<IngredientCategory> findByRestaurantId(int id);

}
