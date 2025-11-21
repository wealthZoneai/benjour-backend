package com.wzgai.DTO;

import java.util.List;

import com.wzgai.records.OrderResponse;

public record MerchantOrdersResponse(
        Long merchantId,
        List<OrderResponse> orders
) {}
