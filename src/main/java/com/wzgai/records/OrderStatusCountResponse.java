
package com.wzgai.records;

import java.util.List;

public record OrderStatusCountResponse(
        Long merchantId,
        List<StatusCountItem> orderStatusCounts
) {}