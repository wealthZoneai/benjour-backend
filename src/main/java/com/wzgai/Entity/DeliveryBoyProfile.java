package com.wzgai.Entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "delivery_boy_profile")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeliveryBoyProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Personal Information
    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    private String fatherName;

    @Column(nullable = false)
    private LocalDate dob;

    // Contact Info
    @Column(nullable = false, unique = true, length = 15)
    private String primaryMobile;

    @Column(nullable = false, length = 15)
    private String whatsappMobile;

    @Column(length = 15)
    private String secondaryMobile;

    // Other details
    private String bloodGroup;
    private String city;

    // Stores comma separated values like: "Hindi, English, Telugu"
    @Column(columnDefinition = "TEXT")
    private String languages;

    // Image path
    private String profilePhotoPath;

    // Optional
    private String referralCode;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "delivery_boy_id", nullable = false)  // FK to DeliveryBoy
    private DeliveryBoy deliveryBoy;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
    
    @Column(nullable = false)
    private Boolean activeStatus = false;   // false = offline/inactive, true = active
    
    @Column(length = 15, unique = true)
    private String mobileNumber;


}
