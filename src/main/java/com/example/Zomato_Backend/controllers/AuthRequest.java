package com.example.Zomato_Backend.controllers;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthRequest {
 private String email;
 private String password;
}
