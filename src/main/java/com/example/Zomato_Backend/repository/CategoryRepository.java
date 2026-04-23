package com.example.Zomato_Backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Zomato_Backend.models.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
	public List<Category> findByRestaurantId(int restuarantId);

}
