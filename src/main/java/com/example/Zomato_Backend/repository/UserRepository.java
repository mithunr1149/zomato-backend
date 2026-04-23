package com.example.Zomato_Backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Zomato_Backend.models.User;

public interface UserRepository extends JpaRepository<User, Integer>{
	   User findByEmail(String email);
}
