package com.wzgai.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wzgai.DTO.DeliveryBoyProfileDTO;
import com.wzgai.DTO.UpdateMobileNumberDTO;
import com.wzgai.Entity.DeliveryBoyProfile;
import com.wzgai.Repository.DeliveryBoyProfileRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DeliveryBoyStatusService {

    private final DeliveryBoyProfileRepository repository;

    @Transactional
    public String updateStatus(Long id, boolean status) {
        DeliveryBoyProfile profile = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        profile.setActiveStatus(status);
        repository.save(profile);

        return status ? "Delivery Boy is now ACTIVE" : "Delivery Boy is now INACTIVE";
    }
    
    
    public List<DeliveryBoyProfileDTO> getActiveDeliveryBoys() {

        List<DeliveryBoyProfile> profiles = repository.findByActiveStatusTrue();

        return profiles.stream()
                .map(profile -> DeliveryBoyProfileDTO.builder()
                        .id(profile.getId())
                        .firstName(profile.getFirstName())
                        .lastName(profile.getLastName())
                        .primaryMobile(profile.getPrimaryMobile())
                        .activeStatus(profile.getActiveStatus())
                        .build()
                )
                .collect(Collectors.toList());
    }
    
    public String updateMobileNumber(UpdateMobileNumberDTO dto) {

        DeliveryBoyProfile profile = repository.findById(dto.getProfileId())
                .orElseThrow(() -> new RuntimeException("DeliveryBoy Profile Not Found!"));

        profile.setMobileNumber(dto.getMobileNumber());
        repository.save(profile);

        return "Mobile Number Updated Successfully!";
    }
}
