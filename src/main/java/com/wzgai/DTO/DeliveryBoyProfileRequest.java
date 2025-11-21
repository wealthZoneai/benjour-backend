package com.wzgai.DTO;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;
import java.time.LocalDate;

@Data
public class DeliveryBoyProfileRequest {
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
    private String referralCode;
    private MultipartFile profilePhoto;
}