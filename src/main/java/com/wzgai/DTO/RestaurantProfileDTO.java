package com.wzgai.DTO;

import java.util.List;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RestaurantProfileDTO {
    private String restaurantName;
    private Long phNo;
    private String address;
    private String description;
    private List<RestaurantTimingDTO> timings;
}
