package com.wzgai.Entity;
 
import java.time.LocalDateTime;

import java.util.List;
 
 
import jakarta.persistence.CascadeType;

import jakarta.persistence.Entity;

import jakarta.persistence.FetchType;

import jakarta.persistence.GeneratedValue;

import jakarta.persistence.GenerationType;

import jakarta.persistence.Id;

import jakarta.persistence.JoinColumn;

import jakarta.persistence.ManyToOne;

import jakarta.persistence.OneToMany;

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

public class Menu {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
 
    private String name;

    private String description;

    private String imageUrl;
 
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
 
    @ManyToOne

    @JoinColumn(name = "merchantId")

    private Merchant merchantProfile;

    @OneToMany(mappedBy = "menu", cascade = CascadeType.ALL,orphanRemoval = true,fetch = FetchType.LAZY)

    private List<MenuItem> menuItemList;

 
    @PrePersist

    protected void onCreate() {

        this.createdAt = LocalDateTime.now();

    }
 
    @PreUpdate

    protected void onUpdate() {

        this.updatedAt = LocalDateTime.now();

    }

}

 