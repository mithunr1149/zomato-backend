package com.example.Zomato_Backend.models;

import java.util.Date;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Food {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String name;
	private String description;
	private int price;
	@ManyToOne
	private Category foodCategory;
	@Column(length=1000)
	@ElementCollection
	private List<String> images;
	private boolean available;
	@ManyToOne
	private Restaurant restaurant;
	private boolean isVegetarian;
	private boolean isSeasonal;
	@ManyToMany
	private List<IngredientsItem>ingredients;
	private Date creationDate;
}
