package com.example.Zomato_Backend.controllers;

import java.util.List;

import com.example.Zomato_Backend.models.Address;
import com.example.Zomato_Backend.models.ContactInformation;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
@Data
public class CreateRestaurantRequest {
	private Long id; 
	private String name;
	private String description; 
	private String cuisineType; 
	private Address address;
	private ContactInformation contactInformation;
	@JsonProperty("openingHours")
	private String openinghours;
	private List<String> images;
}
