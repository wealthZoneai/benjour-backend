package com.wzgai.records;

import java.util.List;

public record MerchantOrdersResponse(
        Long merchantId,
        List<OrderResponse> orders
        
) {
}