package com.wzgai.records;

import java.util.List;
import java.util.Map;

public record SalesAnalyticsResponse(
        Long merchantId,
        Map<String, WeeklySalesResponse> weeklyByDay, 
        List<YearlySalesResponse> yearlyByYear         
) {}