package com.wzgai.DTO;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class DeliveryBoyProfileResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String fatherName;
    private LocalDate dob;
    private String primaryMobile;
    private String whatsappMobile;
    private String secondaryMobile;
    private String bloodGroup;
    private String city;
    private String languages;
    private String profilePhotoUrl;
    private String referralCode;
    private Long deliveryBoyId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}