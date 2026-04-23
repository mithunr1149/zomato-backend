package com.example.Zomato_Backend.models;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data

@Embeddable
public class RestaurantDTO {
	
	private String id;
	private String title;
	private String description;
	@Column(length=1000)
	private List<String> images;
	
}
