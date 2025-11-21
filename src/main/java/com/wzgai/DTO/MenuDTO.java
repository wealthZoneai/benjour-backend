package com.wzgai.DTO;

import java.util.List;

import lombok.AllArgsConstructor;
 
import lombok.Builder;
 
import lombok.Getter;
 
import lombok.NoArgsConstructor;
 
import lombok.Setter;

@Getter
 
@Setter
 
@AllArgsConstructor

@Builder
 
public class MenuDTO {
 
    private Long id;
 
    private String name;
 
    private List<MenuItemDTO> menuItems;
 
    private String description;
 
    private String imageUrl;

    // Constructors
 
    public MenuDTO() {}
 
    public MenuDTO(Long id, String name) {
 
        this.id = id;
 
        this.name = name;
 
    }
 
    public MenuDTO(Long id, String name, String description, String imageUrl) {
 
        this.id = id;
 
        this.name = name;
 
        this.description = description;
 
        this.imageUrl = imageUrl;
 
    }

 
}
 
 