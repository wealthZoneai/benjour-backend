package com.wzgai.records;

import java.util.List;
import java.util.Map;

public record MerchantOrdersResponseWithCounts(
        Long merchantId,
        List<OrderResponse> orders,
        List<StatusCountItem> orderStatusCounts
) {}