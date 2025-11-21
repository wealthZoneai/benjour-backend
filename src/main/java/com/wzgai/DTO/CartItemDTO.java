package com.wzgai.DTO;
 
import lombok.*;

import java.math.BigDecimal;
 
@Getter

@Setter

@AllArgsConstructor

@NoArgsConstructor

@Builder

public class CartItemDTO {

    private Long menuItemId;

    private String itemName;

    private String imageUrl;

    private Integer quantity;

    private BigDecimal price;

    private BigDecimal subTotal;

}

 