package com.wzgai.Entity;
 
import java.time.LocalTime;

import java.util.List;
 
import jakarta.persistence.CascadeType;

import jakarta.persistence.Entity;

import jakarta.persistence.FetchType;

import jakarta.persistence.GeneratedValue;

import jakarta.persistence.GenerationType;

import jakarta.persistence.Id;

import jakarta.persistence.JoinColumn;

import jakarta.persistence.ManyToOne;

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

public class RestaurantProfile {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
 
    private String restaurantName;

    private Long phNo;

    private String address;

    private String description;

    @OneToMany(mappedBy = "restaurantProfile",cascade = CascadeType.ALL,fetch = FetchType.LAZY,orphanRemoval = true)

    private List<RestaurantTimings>restaurantTimings;
 
    @ManyToOne

    @JoinColumn(name = "merchant_profile_id")

    private Merchant merchantProfile;

}

 