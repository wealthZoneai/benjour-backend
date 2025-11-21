package com.wzgai.DTO;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
public class CartResponseDTO {

    private Long cartId;
    private BigDecimal totalAmount;
    private List<ItemDetail> items;

    @Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
    public static class ItemDetail {
        private Long cartItemId;
        private Long menuItemId;
        private String itemName;
        private BigDecimal price;
        private int quantity;
        private BigDecimal itemTotalPrice;
    }
}
