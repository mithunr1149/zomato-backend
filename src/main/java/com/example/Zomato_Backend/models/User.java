//package models;
//
//import java.util.Date;
//import java.util.List;
//
//import com.fasterxml.jackson.annotation.JsonIgnore;
//
//import jakarta.annotation.Generated;
//import jakarta.persistence.CascadeType;
//import jakarta.persistence.ElementCollection;
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.OneToMany;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//
//@Entity
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//public class User {
//	@Id
//	@GeneratedValue(strategy = GenerationType.AUTO)
//private int id;
//private String fullName;
//private String email;
//private String password;
//private USER_ROLE role;
//@JsonIgnore
//@OneToMany(cascade = CascadeType.ALL ,orphanRemoval = true, mappedBy = "customer")
//private List<Order> orders;
//@ElementCollection
//private List<RestaurantDTO> favorites;
//@OneToMany(cascade = CascadeType.ALL ,orphanRemoval = true)
//private List<Address> addresses;
//
//}
package com.example.Zomato_Backend.models;
import java.util.Collection;
import java.util.List;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String fullName;
    private String email;
    private String password;

    @Enumerated(EnumType.STRING)  
    private USER_ROLE role=USER_ROLE.CUSTOMER;

    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL ,orphanRemoval = true, mappedBy = "customer")
    private List<Order> orders;

    @ElementCollection
    private List<RestaurantDTO> favorites;

    @OneToMany(cascade = CascadeType.ALL ,orphanRemoval = true)
    private List<Address> addresses;

    // 🔑 Implement UserDetails methods
    @Override
    @JsonIgnore
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(role.name()));
    }

    @Override
    @JsonIgnore
    public String getUsername() {
        return email;
    }

    @Override
    @JsonIgnore
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    @JsonIgnore
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    @JsonIgnore
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    @JsonIgnore
    public boolean isEnabled() {
        return true;
    }
}
