package com.example.Zomato_Backend.controllers;

import lombok.Data;

@Data
public class IngredientRequest {
private String name;
private int categoryId;
private int restaurantId;

}
