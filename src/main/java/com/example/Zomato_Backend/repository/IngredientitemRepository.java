package com.example.Zomato_Backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Zomato_Backend.models.IngredientsItem;

public interface IngredientitemRepository extends JpaRepository<IngredientsItem, Integer>{
	List<IngredientsItem> findByRestaurantId(int id);

}
