package com.wzgai.DTO;

import java.util.List;
 
import lombok.AllArgsConstructor;

import lombok.Builder;

import lombok.Getter;

import lombok.NoArgsConstructor;

import lombok.Setter;

@Getter

@Setter

@AllArgsConstructor

@NoArgsConstructor

@Builder
 
public class RestaurantDTO {
 
    private Long merchantId;
 
    private String restaurantName;
 
    private Double distanceKm;
 
    private String imageUrl;
 
    private String phoneNumber;
 
    private List<MenuDTO> menus;

 
}
 
 