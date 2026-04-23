package com.example.Zomato_Backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.Zomato_Backend.models.Food;

public interface FoodRepository extends JpaRepository<Food, Integer>{
	
	 List<Food> findByRestaurantId(int id);
	  @Query("SELECT f FROM Food f WHERE LOWER(f.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
	           "OR LOWER(f.foodCategory) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	    List<Food> searchFood(@Param("keyword") String keyword);
	

}
