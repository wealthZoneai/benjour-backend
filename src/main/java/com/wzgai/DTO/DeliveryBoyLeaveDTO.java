package com.wzgai.DTO;

import java.time.LocalDate;

import com.wzgai.Entity.LeaveStatus;

import lombok.Data;

@Data
public class DeliveryBoyLeaveDTO {

    private Long id;
    private Integer days;
    private LocalDate fromDate;
    private LocalDate toDate;
    private String reason;
    private String comments;
    private LeaveStatus status;
    private Long deliveryBoyId;
}
