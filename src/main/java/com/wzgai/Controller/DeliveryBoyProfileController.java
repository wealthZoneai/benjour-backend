package com.wzgai.Controller;

import com.wzgai.DTO.DeliveryBoyProfileRequest;
import com.wzgai.DTO.DeliveryBoyProfileResponse;
import com.wzgai.Service.DeliveryBoyProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/DeliveryBoyProfile")
@RequiredArgsConstructor
public class DeliveryBoyProfileController {

    private final DeliveryBoyProfileService profileService;

    @PostMapping(value = "/SaveDeliveryBoyProfile/{deliveryBoyId}", consumes = "multipart/form-data")
    public ResponseEntity<DeliveryBoyProfileResponse> createProfile(
            @PathVariable Long deliveryBoyId,
            @ModelAttribute DeliveryBoyProfileRequest req) {
        return ResponseEntity.status(201).body(profileService.createProfile(deliveryBoyId, req));
    }

    @GetMapping("/GetAllDeliveryBoyProfiles")
    public ResponseEntity<List<DeliveryBoyProfileResponse>> getAllProfiles() {
        return ResponseEntity.ok(profileService.getAllProfiles());
    }

    @GetMapping("/GetDeliveryBoyProfileById/{id}")
    public ResponseEntity<DeliveryBoyProfileResponse> getProfileById(@PathVariable Long id) {
        return ResponseEntity.ok(profileService.getProfileById(id));
    }

    @PutMapping(value = "/UpdateDeliveryBoyProfileById/{id}", consumes = "multipart/form-data")
    public ResponseEntity<DeliveryBoyProfileResponse> updateProfile(
            @PathVariable Long id,
            @ModelAttribute DeliveryBoyProfileRequest req) {
        return ResponseEntity.ok(profileService.updateProfile(id, req));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<?> handleException(RuntimeException e) {
        return ResponseEntity.status(400).body(Map.of("error", e.getMessage()));
    }
}