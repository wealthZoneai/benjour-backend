package com.wzgai.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MerchantDTO {
    private Long merchantId;
    private String restaurantName;
    private String restaurantDescription;
    private String restaurantRegistrationNumber;
    private String aboutRestaurant;
    private String location;
    private String phoneNumber;
    private String email;
    private String image;
    private Double latitude;
    private Double longitude;
    private String lastLogin;
}
