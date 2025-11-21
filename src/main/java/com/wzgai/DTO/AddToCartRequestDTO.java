package com.wzgai.DTO;

import lombok.Data;

@Data
public class AddToCartRequestDTO {
    private Long itemId;
    private Integer quantity;
}
