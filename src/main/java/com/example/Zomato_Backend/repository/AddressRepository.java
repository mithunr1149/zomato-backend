package com.example.Zomato_Backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Zomato_Backend.models.Address;

public interface AddressRepository extends JpaRepository<Address, Integer>{

}
