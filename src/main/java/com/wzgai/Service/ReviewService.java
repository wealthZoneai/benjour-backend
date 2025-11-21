package com.wzgai.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.stereotype.Service;

import com.wzgai.DTO.ReviewRequestDTO;
import com.wzgai.DTO.ReviewResponseDTO;
import com.wzgai.Entity.Order;
import com.wzgai.Entity.Review;
import com.wzgai.Repository.OrderRepository;
import com.wzgai.Repository.ReviewRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final OrderRepository orderRepository;

    public String submitReview(ReviewRequestDTO request) {

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found using orderId"));

        Review review = Review.builder()
                .order(order)                                      
                .orderNumber(order.getOrderNumber())              
                .restaurantRating(request.getRestaurantRating())
                .restaurantReview(request.getRestaurantReview())
                .deliveryBoyRating(request.getDeliveryBoyRating())
                .deliveryBoyReview(request.getDeliveryBoyReview())
                .customer(order.getCustomer())                     
                .merchant(order.getMerchant())                    
                .deliveryBoy(order.getDeliveryBoy())               
                .createdAt(LocalDateTime.now())
                .build();

        reviewRepository.save(review);

        return "Review submitted successfully!";
    }
    
    
    public List<ReviewResponseDTO> getRestaurantReviews(Long merchantId) {

        List<Review> reviews = reviewRepository.findByMerchant_Id(merchantId);

        return reviews.stream().map(review -> ReviewResponseDTO.builder()
                .customerId(review.getCustomer().getId())
                .customerName(review.getCustomer().getUsername())
                .rating(review.getRestaurantRating())
                .reviewText(review.getRestaurantReview())
                .daysAgo(getTimeDifference(review.getCreatedAt()))
                .build()
        ).toList();
    }

    public List<ReviewResponseDTO> getDeliveryBoyReviews(Long deliveryBoyId) {

        List<Review> reviews = reviewRepository.findByDeliveryBoy_Id(deliveryBoyId);

        return reviews.stream().map(review -> ReviewResponseDTO.builder()
                .customerId(review.getCustomer().getId())
                .customerName(review.getCustomer().getUsername())
                .rating(review.getDeliveryBoyRating())
                .reviewText(review.getDeliveryBoyReview())
                .daysAgo(getTimeDifference(review.getCreatedAt()))
                .build()
        ).toList();
    }

    /** Utility method: convert LocalDateTime to "x days ago" */
    private String getTimeDifference(LocalDateTime createdAt) {
        long days = ChronoUnit.DAYS.between(createdAt, LocalDateTime.now());

        if (days == 0) {
            long hours = ChronoUnit.HOURS.between(createdAt, LocalDateTime.now());
            if (hours == 0) {
                long minutes = ChronoUnit.MINUTES.between(createdAt, LocalDateTime.now());
                return minutes + " min ago";
            }
            return hours + " hours ago";
        }

        return days + " days ago";
    }

}
