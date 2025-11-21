package com.wzgai.Entity;
 
import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 
@Entity

@Getter

@Setter

@AllArgsConstructor

@NoArgsConstructor

@Builder

public class MenuItem {
 
    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
 
    private String itemName;

    private String itemDescription;

    private BigDecimal price;

    private String imageUrl;

    private Boolean available ;

    private String itemType;

    private Integer preparationTime;

    private Double discount;

    @Column(columnDefinition = "TEXT")

    private String ingredients;
 
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
 
    @PrePersist

    protected void onCreate() {

        this.createdAt = LocalDateTime.now();

    }
 
    @PreUpdate

    protected void onUpdate() {

        this.updatedAt = LocalDateTime.now();

    }
 
    @ManyToOne

    @JoinColumn(name = "menu_id")

    private Menu menu;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_profile_id")
    private RestaurantProfile restaurantProfile;

}

 