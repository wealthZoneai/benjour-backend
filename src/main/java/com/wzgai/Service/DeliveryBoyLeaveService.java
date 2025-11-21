package com.wzgai.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.wzgai.DTO.DeliveryBoyLeaveDTO;
import com.wzgai.Entity.*;
import com.wzgai.Repository.*;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DeliveryBoyLeaveService {

    private final DeliveryBoyLeaveRepository leaveRepo;
    private final DeliveryBoyRepository deliveryBoyRepository;
    private final DeliveryBoyProfileRepository profileRepository;

    // POST - Ask for leave
    public DeliveryBoyLeaveDTO applyLeave(Long deliveryBoyId, DeliveryBoyLeaveDTO dto) {

        DeliveryBoy boy = deliveryBoyRepository.findById(deliveryBoyId)
            .orElseThrow(() -> new RuntimeException("Delivery boy not found"));

        DeliveryBoyLeave leave = DeliveryBoyLeave.builder()
                .days(dto.getDays())
                .fromDate(dto.getFromDate())
                .toDate(dto.getToDate())
                .reason(dto.getReason())
                .comments(dto.getComments())
                .status(LeaveStatus.PENDING)
                .deliveryBoy(boy)
                .build();

        DeliveryBoyLeave savedLeave = leaveRepo.save(leave);

        return convertToDTO(savedLeave);  
    }


    // GET ALL
    public List<DeliveryBoyLeaveDTO> getAllLeaves() {
        return leaveRepo.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // GET BY DELIVERY BOY ID
    public List<DeliveryBoyLeaveDTO> getLeavesByDeliveryBoyId(Long deliveryBoyId) {
        return leaveRepo.findByDeliveryBoy_Id(deliveryBoyId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // ✅ UPDATE STATUS (Approved / Rejected)
    public DeliveryBoyLeaveDTO updateLeaveStatus(Long leaveId, LeaveStatus status) {
        DeliveryBoyLeave leave = leaveRepo.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave request not found"));

        leave.setStatus(status);

        if (status == LeaveStatus.APPROVED) {
            DeliveryBoyProfile profile = leave.getDeliveryBoy().getProfile();
            profile.setActiveStatus(false);
            profileRepository.save(profile);
        }

        leaveRepo.save(leave);

        return convertToDTO(leave);
    }

    // Convert Entity → DTO
    private DeliveryBoyLeaveDTO convertToDTO(DeliveryBoyLeave leave) {
        DeliveryBoyLeaveDTO dto = new DeliveryBoyLeaveDTO();
        dto.setId(leave.getId());
        dto.setDays(leave.getDays());
        dto.setFromDate(leave.getFromDate());
        dto.setToDate(leave.getToDate());
        dto.setReason(leave.getReason());
        dto.setComments(leave.getComments());
        dto.setStatus(leave.getStatus());
        dto.setDeliveryBoyId(leave.getDeliveryBoy().getId());
        dto.setDeliveryBoyId(leave.getDeliveryBoy().getId());
        return dto;
    }
}
