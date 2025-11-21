package com.wzgai.DTO;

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
public class ReviewRequestDTO {

    private Long orderId;
    private String orderNumber; 
    private Integer restaurantRating;
    private String restaurantReview;
    private Integer deliveryBoyRating;
    private String deliveryBoyReview;
}
