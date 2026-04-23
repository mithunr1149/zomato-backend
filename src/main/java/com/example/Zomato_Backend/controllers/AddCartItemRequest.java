package com.example.Zomato_Backend.controllers;

import java.util.List;

import lombok.Data;

@Data
public class AddCartItemRequest {
	private int foodId;
	private int quantity;
	private List<String>ingredients;

}
