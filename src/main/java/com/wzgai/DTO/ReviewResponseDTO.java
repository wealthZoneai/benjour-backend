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
public class ReviewResponseDTO {

    private Long customerId;
    private String customerName;

    private Integer rating;
    private String reviewText;

    private String daysAgo; // Example: "2 days ago"
}
