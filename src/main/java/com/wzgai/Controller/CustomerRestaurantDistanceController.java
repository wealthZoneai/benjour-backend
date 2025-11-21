package com.wzgai.Controller;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wzgai.DTO.RestaurantDTO;
import com.wzgai.Service.CustomerRestaurantDistanceService;
 
@RestController

@RequestMapping("/FindRestaurants")

public class CustomerRestaurantDistanceController {
 
	@Autowired

	CustomerRestaurantDistanceService customerRestaurantDistanceService;

	  @GetMapping("/restaurants/nearest")

	    public List<RestaurantDTO> getNearestRestaurants(

	            @RequestParam double lat,

	            @RequestParam double lon,

	            @RequestParam(required = false) Double maxDistance

	    ) {

	        return customerRestaurantDistanceService.getNearestRestaurants(lat, lon, maxDistance);

	    }

}

 