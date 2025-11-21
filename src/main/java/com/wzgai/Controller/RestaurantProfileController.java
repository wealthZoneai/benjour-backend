package com.wzgai.Controller;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
 
import com.wzgai.DTO.RestaurantProfileDTO;

import com.wzgai.Entity.RestaurantProfile;

import com.wzgai.Service.RestaurantProfileService;
 
@RestController

@RequestMapping("/RestaurantProfile")

public class RestaurantProfileController {
 
    @Autowired

    private RestaurantProfileService restaurantProfileService;
 
    // CREATE

    @PostMapping("/save/{merchantId}")
    public ResponseEntity<?> createProfile(
            @RequestBody RestaurantProfileDTO dto,
            @PathVariable("merchantId") Long merchantId) {
        RestaurantProfileDTO saved = restaurantProfileService.createProfile(dto, merchantId);
        return ResponseEntity.ok(saved);
    }
 
    // GET ALL

    @GetMapping("/getAll")
    public ResponseEntity<List<RestaurantProfileDTO>> getAllProfiles() {
        return ResponseEntity.ok(restaurantProfileService.getAllProfiles());
    }
 
    // GET BY ID

    @GetMapping("/getById/{id}")
    public ResponseEntity<RestaurantProfileDTO> getProfileById(@PathVariable Long id) {
        return ResponseEntity.ok(restaurantProfileService.getProfileById(id));
    }
 
    // UPDATE

    @PutMapping("/update/{id}")
    public ResponseEntity<RestaurantProfileDTO> updateProfile(
            @PathVariable Long id,
            @RequestBody RestaurantProfileDTO dto) {
        return ResponseEntity.ok(restaurantProfileService.updateProfile(id, dto));
    }
 
    // DELETE

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteProfile(@PathVariable Long id) {
        return ResponseEntity.ok(restaurantProfileService.deleteProfile(id));
  }

}

 