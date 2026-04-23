package com.example.Zomato_Backend.service;

import java.util.List;

import com.example.Zomato_Backend.models.Category;
import com.example.Zomato_Backend.models.IngredientsItem;

import lombok.Data;

@Data
public class CreateFoodRequest {
	private String name;
	private String description;
	private long price;
	private Category category;
	private List<String> images;
	private int restaurantId;
	private boolean vegetarian;
	private boolean seasonal;
	private List<IngredientsItem>ingredients;
}
