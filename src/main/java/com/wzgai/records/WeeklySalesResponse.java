package com.wzgai.records;

import java.math.BigDecimal;

public record WeeklySalesResponse(
        String dayOfWeek,  
        long orderCount,
        BigDecimal totalSales
) {}