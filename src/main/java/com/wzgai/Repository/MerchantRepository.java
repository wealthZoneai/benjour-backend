package com.wzgai.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wzgai.DTO.RestaurantDTO;
import com.wzgai.Entity.Merchant;

public interface MerchantRepository extends JpaRepository<Merchant, Long> {
    Optional<Merchant> findByEmail(String email);
    
    
    
    @Query(value = """
		    SELECT
		        m.id AS merchantId,
		        COALESCE(m.restaurant_name, 'Unnamed Restaurant') AS restaurantName,
		        ST_Distance_Sphere(
		            POINT(m.longitude, m.latitude),
		            POINT(:userLon, :userLat)
		        ) / 1000 AS distanceKm,
		        COALESCE(m.image, 'https://images.wzgai.co.in/menu/default.jpg') AS imageUrl,
		        COALESCE(m.phone_number, 'N/A') AS phoneNumber
		    FROM merchant_profile m
		    WHERE
		        m.latitude IS NOT NULL
		        AND m.longitude IS NOT NULL
		        AND m.latitude != 0
		        AND m.longitude != 0
		        AND ST_Distance_Sphere(POINT(m.longitude, m.latitude), POINT(:userLon, :userLat)) <= (:maxDistanceKm * 1000)
		    ORDER BY distanceKm ASC
		""", nativeQuery = true)
		List<RestaurantDTO> findNearestRestaurants(
		    @Param("userLat") double userLat,
		    @Param("userLon") double userLon,
		    @Param("maxDistanceKm") Double maxDistanceKm
		);
 
 
 
 
}

