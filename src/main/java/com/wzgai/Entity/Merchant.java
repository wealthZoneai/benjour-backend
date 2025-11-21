package com.wzgai.Entity;
 
import java.time.LocalDateTime;

import java.util.List;
 
import jakarta.persistence.CascadeType;

import jakarta.persistence.Column;

import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;

import jakarta.persistence.GenerationType;

import jakarta.persistence.Id;

import jakarta.persistence.OneToMany;

import lombok.AllArgsConstructor;

import lombok.Builder;

import lombok.Getter;

import lombok.NoArgsConstructor;

import lombok.Setter;
 
@Entity

@Getter

@Setter

@AllArgsConstructor

@NoArgsConstructor

@Builder

public class Merchant {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
 
    
 
    private String image;

    private String restaurantName;

    private String location;

    private String phoneNumber;

    private String lastLogin;

    private double latitude;

    private double longitude;
 
    @Column(nullable=false)

    private String username;

    @Column(nullable=false, unique=true)

    private String email;

    @Column(nullable=false)

    private String password;

    private boolean enabled = false;

    private String otp;

    private LocalDateTime otpExpiry;
    
    @Column(length = 500)
    private String restaurantDescription;

    @Column(unique = true)
    private String restaurantRegistrationNumber;

    @Column(length = 2000)
    private String aboutRestaurant;

 
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "merchantProfile", orphanRemoval = true)

    private List<Menu> menus;
 
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "merchantProfile", orphanRemoval = true)

    private List<RestaurantProfile> restaurantProfiles;

    @OneToMany(mappedBy = "merchant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Order> orders;

}

 