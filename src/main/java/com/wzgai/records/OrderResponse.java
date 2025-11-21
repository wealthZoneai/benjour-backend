package com.wzgai.records;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponse {

    private Long orderId;
    private LocalDateTime orderDate;
    private String customerName;
    private String customerEmail;
    private String customerNumber;
    private String receiverPhoneNumber;

    private List<ItemDetail> items;
    private BigDecimal totalAmount;
    private String status;
    private String orderNumber;
    
    private String deliveryAddress;

    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ItemDetail {
        private String productName;
        private Integer quantity;
        private BigDecimal totalPrice;
    }
}
