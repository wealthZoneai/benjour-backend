package com.wzgai.records;

import java.math.BigDecimal;

public record YearlySalesResponse(
        String year,     
        long orderCount,
        BigDecimal totalSalesIncome
) {}