package com.wzgai.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wzgai.DTO.DeliveryBoyProfileDTO;
import com.wzgai.DTO.UpdateMobileNumberDTO;
import com.wzgai.Service.DeliveryBoyStatusService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/DeliveryBoy")
@RequiredArgsConstructor
public class DeliveryBoyStatusController {

    private final DeliveryBoyStatusService statusService;

   
    @PatchMapping("/ActiveStatus/{id}")
    public ResponseEntity<String> updateStatus(
            @PathVariable Long id,
            @RequestParam boolean status) {

        String message = statusService.updateStatus(id, status);
        return ResponseEntity.ok(message);
    }
    
    
    @GetMapping("/getDeliveryBoysWithAcitve")
    public ResponseEntity<List<DeliveryBoyProfileDTO>> getActiveDeliveryBoys() {
        return ResponseEntity.ok(statusService.getActiveDeliveryBoys());
    }
    
    @PutMapping("/submitMobileNumber")
    public ResponseEntity<String> updateMobile(@RequestBody UpdateMobileNumberDTO dto) {
        return ResponseEntity.ok(statusService.updateMobileNumber(dto));
    }
}
