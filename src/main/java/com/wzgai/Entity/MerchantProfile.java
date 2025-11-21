//package com.wzgai.Entity;
//
//import jakarta.persistence.*;
//import lombok.*;
//
//import java.util.List;
//
//@Entity
//@Getter
//@Setter
//@AllArgsConstructor
//@NoArgsConstructor
//@Builder
//public class MerchantProfile {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @OneToOne
//    @JoinColumn(name = "user_id")
//    private User user;
//
//    private String image;
//    private String restaurantName;
//    private String location;
//    private String phoneNumber;
//    private String lastLogin;
//    
//
//    @OneToMany(cascade = CascadeType.ALL, mappedBy = "merchantProfile", orphanRemoval = true)
//    private List<Menu> menus;
//
//    @OneToMany(cascade = CascadeType.ALL, mappedBy = "merchantProfile", orphanRemoval = true)
//    private List<RestaurantProfile> restaurantProfiles;
//}
