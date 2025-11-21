package com.wzgai.Service;

import com.wzgai.DTO.DeliveryBoyProfileRequest;
import com.wzgai.DTO.DeliveryBoyProfileResponse;
import com.wzgai.Entity.DeliveryBoy;
import com.wzgai.Entity.DeliveryBoyProfile;
import com.wzgai.Repository.DeliveryBoyProfileRepository;
import com.wzgai.Repository.DeliveryBoyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DeliveryBoyProfileService {

    private final DeliveryBoyProfileRepository profileRepo;
    private final DeliveryBoyRepository deliveryBoyRepo;

    @Value("${profile.photo.upload-dir:K:/BenjourImageStorage/profiles}")
    private String uploadDir;

    public DeliveryBoyProfileResponse createProfile(Long deliveryBoyId, DeliveryBoyProfileRequest req) {
        DeliveryBoy deliveryBoy = deliveryBoyRepo.findById(deliveryBoyId)
                .orElseThrow(() -> new RuntimeException("Delivery boy not found: " + deliveryBoyId));

        if (profileRepo.existsById(deliveryBoyId)) {
            throw new RuntimeException("Profile already exists");
        }

        if (req.getPrimaryMobile() != null && 
            profileRepo.existsByPrimaryMobileAndDeliveryBoyIdNot(req.getPrimaryMobile(), deliveryBoyId)) {
            throw new RuntimeException("Primary mobile already in use");
        }

        DeliveryBoyProfile profile = mapToEntity(req, new DeliveryBoyProfile());
        profile.setDeliveryBoy(deliveryBoy);
        profile.setCreatedAt(LocalDateTime.now());
        profile.setUpdatedAt(LocalDateTime.now());

        if (req.getProfilePhoto() != null && !req.getProfilePhoto().isEmpty()) {
            profile.setProfilePhotoPath(savePhoto(req.getProfilePhoto(), deliveryBoyId));
        }

        profile = profileRepo.save(profile);
        return mapToResponse(profile);
    }

    public List<DeliveryBoyProfileResponse> getAllProfiles() {
        return profileRepo.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public DeliveryBoyProfileResponse getProfileById(Long id) {
        DeliveryBoyProfile profile = profileRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Profile not found: " + id));
        return mapToResponse(profile);
    }

    public DeliveryBoyProfileResponse updateProfile(Long id, DeliveryBoyProfileRequest req) {
        DeliveryBoyProfile profile = profileRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Profile not found: " + id));

        if (req.getPrimaryMobile() != null && 
            profileRepo.existsByPrimaryMobileAndDeliveryBoyIdNot(req.getPrimaryMobile(), profile.getDeliveryBoy().getId())) {
            throw new RuntimeException("Primary mobile already in use");
        }

        mapToEntity(req, profile);
        profile.setUpdatedAt(LocalDateTime.now());

        if (req.getProfilePhoto() != null && !req.getProfilePhoto().isEmpty()) {
            deleteOldPhoto(profile.getProfilePhotoPath());
            profile.setProfilePhotoPath(savePhoto(req.getProfilePhoto(), profile.getDeliveryBoy().getId()));
        }

        profile = profileRepo.save(profile);
        return mapToResponse(profile);
    }

    private String savePhoto(MultipartFile file, Long deliveryBoyId) {
        try {
            Path dir = Paths.get(uploadDir);
            Files.createDirectories(dir);
            String fileName = "profile_" + deliveryBoyId + "_" + System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path filePath = dir.resolve(fileName);
            Files.write(filePath, file.getBytes());
            return filePath.toString();
        } catch (IOException e) {
            throw new RuntimeException("Failed to save photo", e);
        }
    }

    private void deleteOldPhoto(String oldPath) {
        if (oldPath != null) {
            try {
                Files.deleteIfExists(Paths.get(oldPath));
            } catch (IOException e) {
                System.err.println("Failed to delete old photo: " + oldPath);
            }
        }
    }

    private DeliveryBoyProfile mapToEntity(DeliveryBoyProfileRequest req, DeliveryBoyProfile entity) {
        entity.setFirstName(req.getFirstName());
        entity.setLastName(req.getLastName());
        entity.setFatherName(req.getFatherName());
        entity.setDob(req.getDob());
        entity.setPrimaryMobile(req.getPrimaryMobile());
        entity.setWhatsappMobile(req.getWhatsappMobile());
        entity.setSecondaryMobile(req.getSecondaryMobile());
        entity.setBloodGroup(req.getBloodGroup());
        entity.setCity(req.getCity());
        entity.setLanguages(req.getLanguages());
        entity.setReferralCode(req.getReferralCode());
        return entity;
    }

    private DeliveryBoyProfileResponse mapToResponse(DeliveryBoyProfile entity) {
        DeliveryBoyProfileResponse res = new DeliveryBoyProfileResponse();
        res.setId(entity.getId());
        res.setFirstName(entity.getFirstName());
        res.setLastName(entity.getLastName());
        res.setFatherName(entity.getFatherName());
        res.setDob(entity.getDob());
        res.setPrimaryMobile(entity.getPrimaryMobile());
        res.setWhatsappMobile(entity.getWhatsappMobile());
        res.setSecondaryMobile(entity.getSecondaryMobile());
        res.setBloodGroup(entity.getBloodGroup());
        res.setCity(entity.getCity());
        res.setLanguages(entity.getLanguages());
        res.setProfilePhotoUrl(entity.getProfilePhotoPath());
        res.setReferralCode(entity.getReferralCode());
        res.setDeliveryBoyId(entity.getDeliveryBoy().getId());
        res.setCreatedAt(entity.getCreatedAt());
        res.setUpdatedAt(entity.getUpdatedAt());
        return res;
    }
}