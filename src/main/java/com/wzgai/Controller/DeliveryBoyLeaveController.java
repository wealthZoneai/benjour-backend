package com.wzgai.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wzgai.DTO.DeliveryBoyLeaveDTO;
import com.wzgai.Entity.LeaveStatus;
import com.wzgai.Service.DeliveryBoyLeaveService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/Delivery-boy/AskForLeave")
@RequiredArgsConstructor
public class DeliveryBoyLeaveController {

    private final DeliveryBoyLeaveService leaveService;

    // POST - Apply for Leave
    @PostMapping("/Apply")
    public ResponseEntity<DeliveryBoyLeaveDTO> applyLeave(
            @RequestParam Long deliveryBoyId,
            @RequestBody DeliveryBoyLeaveDTO dto) {
        return ResponseEntity.ok(leaveService.applyLeave(deliveryBoyId, dto));
    }

    // GET ALL
    @GetMapping("/GetAllLeaveRequests")
    public ResponseEntity<List<DeliveryBoyLeaveDTO>> getAll() {
        return ResponseEntity.ok(leaveService.getAllLeaves());
    }

    // GET ALL BY DELIVERY BOY ID
    @GetMapping("/GetAllLeavesByDeliveryBoyId")
    public ResponseEntity<List<DeliveryBoyLeaveDTO>> getByBoyId(
            @RequestParam Long deliveryBoyId) {

        return ResponseEntity.ok(leaveService.getLeavesByDeliveryBoyId(deliveryBoyId));
    }

    // UPDATE STATUS (APPROVE / REJECT)
    @PutMapping("/UpdateStatus")
    public ResponseEntity<DeliveryBoyLeaveDTO> updateLeaveStatus(
            @RequestParam Long leaveId,
            @RequestParam LeaveStatus status) {

        return ResponseEntity.ok(leaveService.updateLeaveStatus(leaveId, status));
    }
}
