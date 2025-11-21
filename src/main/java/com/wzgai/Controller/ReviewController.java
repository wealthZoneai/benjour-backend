package com.wzgai.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wzgai.DTO.ReviewRequestDTO;
import com.wzgai.DTO.ReviewResponseDTO;
import com.wzgai.Service.ReviewService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/Reviews_And_Ratings")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping("/submit")
    public ResponseEntity<String> addReview(@RequestBody ReviewRequestDTO request) {
        return ResponseEntity.ok(reviewService.submitReview(request));
    }
    
    @GetMapping("/restaurant/{merchantId}")
    public ResponseEntity<List<ReviewResponseDTO>> getRestaurantReviews(@PathVariable Long merchantId) {
        return ResponseEntity.ok(reviewService.getRestaurantReviews(merchantId));
    }

    @GetMapping("/deliveryboy/{deliveryBoyId}")
    public ResponseEntity<List<ReviewResponseDTO>> getDeliveryBoyReviews(@PathVariable Long deliveryBoyId) {
        return ResponseEntity.ok(reviewService.getDeliveryBoyReviews(deliveryBoyId));
    }
}
