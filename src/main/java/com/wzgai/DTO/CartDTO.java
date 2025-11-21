package com.wzgai.DTO;
 
import java.math.BigDecimal;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 
@Getter

@Setter

@AllArgsConstructor

@NoArgsConstructor

@Builder

public class CartDTO {

    private Long cartId;

    private Long customerId;

    private BigDecimal totalAmount;

    private List<CartItemDTO> items;

}

 