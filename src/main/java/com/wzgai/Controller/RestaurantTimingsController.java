package com.wzgai.Controller;
 
import java.util.List;

import java.util.stream.Collectors;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
 
import com.wzgai.DTO.RestaurantTimingDTO;

import com.wzgai.Entity.RestaurantProfile;

import com.wzgai.Entity.RestaurantTimings;

import com.wzgai.Exception.BadRequestException;

import com.wzgai.Exception.ResourceNotFoundException;

import com.wzgai.Repository.RestaurantProfileRepository;

import com.wzgai.Repository.RestaurantTimingsRepository;
 
@RestController

@RequestMapping("/RestaurantTimings")

public class RestaurantTimingsController {
 
    @Autowired

    private RestaurantTimingsRepository timingsRepository;
 
    @Autowired

    private RestaurantProfileRepository profileRepository;
 
    // CREATE

    @PostMapping("/save/{restaurantProfileId}")

    public ResponseEntity<RestaurantTimingDTO> addTiming(

            @PathVariable Long restaurantProfileId,

            @RequestBody RestaurantTimingDTO dto) {
 
        RestaurantProfile profile = profileRepository.findById(restaurantProfileId)

                .orElseThrow(() -> new ResourceNotFoundException("Restaurant Profile not found"));
 
        RestaurantTimings timing = RestaurantTimings.builder()

                .dayOfWeek(dto.getDayOfWeek())

                .openTime(dto.getOpenTime())

                .closeTime(dto.getCloseTime())

                .isOpen(dto.isOpen())

                .restaurantProfile(profile)

                .build();
 
        RestaurantTimings saved = timingsRepository.save(timing);

        return ResponseEntity.ok(mapToDTO(saved));

    }
 
    // UPDATE

    @PutMapping("/update/{restaurantProfileId}/{timingId}")

    public ResponseEntity<RestaurantTimingDTO> updateTiming(

            @PathVariable Long restaurantProfileId,

            @PathVariable Long timingId,

            @RequestBody RestaurantTimingDTO dto) {
 
        RestaurantProfile profile = profileRepository.findById(restaurantProfileId)

                .orElseThrow(() -> new ResourceNotFoundException("Restaurant Profile not found"));
 
        RestaurantTimings timing = timingsRepository.findById(timingId)

                .orElseThrow(() -> new ResourceNotFoundException("Timing not found"));
 
        timing.setOpenTime(dto.getOpenTime());

        timing.setCloseTime(dto.getCloseTime());

        timing.setOpen(dto.isOpen());

        timing.setRestaurantProfile(profile);
 
        RestaurantTimings updated = timingsRepository.save(timing);

        return ResponseEntity.ok(mapToDTO(updated));

    }
 
    // DELETE

    @DeleteMapping("/delete/{restaurantProfileId}/{timingId}")

    public ResponseEntity<String> deleteTiming(

            @PathVariable Long restaurantProfileId,

            @PathVariable Long timingId) {
 
        RestaurantProfile profile = profileRepository.findById(restaurantProfileId)

                .orElseThrow(() -> new ResourceNotFoundException("Restaurant Profile not found"));
 
        RestaurantTimings timing = timingsRepository.findById(timingId)

                .orElseThrow(() -> new ResourceNotFoundException("Timing not found"));
 
        if (!timing.getRestaurantProfile().getId().equals(profile.getId())) {

            throw new RuntimeException("Timing does not belong to this restaurant profile");

        }
 
        timingsRepository.delete(timing);

        return ResponseEntity.ok("Timing deleted successfully.");

    }
 
    // GET all timings for a restaurant

    @GetMapping("/getAll/{restaurantProfileId}")

    public ResponseEntity<List<RestaurantTimingDTO>> getByRestaurant(

            @PathVariable Long restaurantProfileId) {
 
        RestaurantProfile profile = profileRepository.findById(restaurantProfileId)

                .orElseThrow(() -> new ResourceNotFoundException("Restaurant Profile not found"));
 
        List<RestaurantTimingDTO> timings = profile.getRestaurantTimings()

                .stream()

                .map(this::mapToDTO)

                .collect(Collectors.toList());
 
        return ResponseEntity.ok(timings);

    }

// GET specific timing by ID for a restaurant

    @GetMapping("/getById/{restaurantProfileId}/{timingId}")

    public ResponseEntity<RestaurantTimingDTO> getTimingById(

            @PathVariable Long restaurantProfileId,

            @PathVariable Long timingId) {
 
        RestaurantProfile profile = profileRepository.findById(restaurantProfileId)

                .orElseThrow(() -> new ResourceNotFoundException("Restaurant Profile not found"));
 
        RestaurantTimings timing = timingsRepository.findById(timingId)

                .orElseThrow(() -> new ResourceNotFoundException("Timing not found"));
 
        if (!timing.getRestaurantProfile().getId().equals(profile.getId())) {

            throw new BadRequestException("This timing does not belong to the provided restaurant profile.");

        }
 
        return ResponseEntity.ok(mapToDTO(timing));

    }
 
 
    // Helper mapping

    private RestaurantTimingDTO mapToDTO(RestaurantTimings t) {

        return RestaurantTimingDTO.builder()

        		.restaurantTimingId(t.getRestaurantId())

                .dayOfWeek(t.getDayOfWeek())

                .openTime(t.getOpenTime())

                .closeTime(t.getCloseTime())

                .open(t.isOpen())

                .build();

    }

}

 