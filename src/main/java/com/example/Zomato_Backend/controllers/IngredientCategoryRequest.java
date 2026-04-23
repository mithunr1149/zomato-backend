package com.example.Zomato_Backend.controllers;

import lombok.Data;

@Data
public class IngredientCategoryRequest {
	private String name;
	private int restaurantId;

}
