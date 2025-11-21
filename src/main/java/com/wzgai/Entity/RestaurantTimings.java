package com.wzgai.Entity;

import java.time.LocalTime;

import com.wzgai.DTO.RestaurantProfileDTO;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
public class RestaurantTimings {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long restaurantId;
	
    private String dayOfWeek; 
    private LocalTime openTime;
    private LocalTime closeTime;
    private boolean isOpen;

    @ManyToOne
    @JoinColumn(name = "restaurantProfileId",referencedColumnName = "id")
    private RestaurantProfile restaurantProfile;
}
