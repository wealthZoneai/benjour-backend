package com.wzgai.DTO;

import java.math.BigDecimal;

public record EarningsResponse(
        Long merchantId,
        BigDecimal todayEarnings,      
        BigDecimal thisWeekEarnings,  
        BigDecimal thisMonthEarnings, 
        BigDecimal totalEarnings       
) {}