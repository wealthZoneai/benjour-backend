package com.wzgai.Service;
 
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wzgai.DTO.RestaurantProfileDTO;
import com.wzgai.DTO.RestaurantTimingDTO;
import com.wzgai.Entity.Merchant;
import com.wzgai.Entity.RestaurantProfile;
import com.wzgai.Entity.RestaurantTimings;
import com.wzgai.Repository.MerchantRepository;
import com.wzgai.Repository.RestaurantProfileRepository;
 
@Service
public class RestaurantProfileService {
 
    @Autowired
    private RestaurantProfileRepository restaurantProfileRepository;
 
    @Autowired
    private MerchantRepository merchantProfileRepository;
 
    // CREATE
    public RestaurantProfileDTO createProfile(RestaurantProfileDTO dto, Long merchantId) {
        Merchant merchantProfile = merchantProfileRepository.findById(merchantId)
                .orElseThrow(() -> new RuntimeException("Merchant not found with ID: " + merchantId));
 
        RestaurantProfile profile = RestaurantProfile.builder()
                .restaurantName(dto.getRestaurantName())
                .phNo(dto.getPhNo())
                .address(dto.getAddress())
                .description(dto.getDescription())
                .merchantProfile(merchantProfile)
                .build();
 
        List<RestaurantTimings> timings = getTimings(dto.getTimings(), profile);
        profile.setRestaurantTimings(timings);
        
 
         RestaurantProfile save = restaurantProfileRepository.save(profile);
         
      
         
         return mapToRestaurantProfile(save);
    }
 
  
	// GET ALL
    public List<RestaurantProfileDTO> getAllProfiles() {
       List<RestaurantProfile> all = restaurantProfileRepository.findAll();
       return mapToGetAllResponses(all);
    }
	private List<RestaurantProfileDTO> mapToGetAllResponses(List<RestaurantProfile> all) {
		return all.stream().map(profile->
			  RestaurantProfileDTO.builder()
			  .restaurantName(profile.getRestaurantName())
			  .phNo(profile.getPhNo())
			  .address(profile.getAddress())
			  .description(profile.getDescription())
			  .timings(profile.getRestaurantTimings().stream().map(timing->
			  			RestaurantTimingDTO.builder()
			  			.open(timing.isOpen())
			  			.openTime(timing.getOpenTime())
			  			.closeTime(timing.getCloseTime())
			  			.dayOfWeek(timing.getDayOfWeek())
			  			.build()
					  ).toList())
			  .build()
				).toList();
	}
 
 
	// GET BY ID
    public RestaurantProfileDTO getProfileById(Long id) {
      RestaurantProfile restaurantProfile = restaurantProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant Profile not found with ID: " + id));
         return mapToRestaurantProfile(restaurantProfile);
    }
 
    public RestaurantProfileDTO updateProfile(Long id, RestaurantProfileDTO dto) {
        RestaurantProfile profile = restaurantProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant Profile not found with ID: " + id));

        profile.setRestaurantName(dto.getRestaurantName());
        profile.setPhNo(dto.getPhNo());
        profile.setAddress(dto.getAddress());
        profile.setDescription(dto.getDescription());

        // Don't modify timings here — handled in RestaurantTimingController

        RestaurantProfile saved = restaurantProfileRepository.save(profile);
        return mapToRestaurantProfile(saved);
    }
 
    // DELETE
    public String deleteProfile(Long id) {
        RestaurantProfile profile = restaurantProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant Profile not found with ID: " + id));
        restaurantProfileRepository.delete(profile);
        return "Restaurant Profile deleted successfully.";
    }
 
    // Helper method
    private List<RestaurantTimings> getTimings(List<RestaurantTimingDTO> timings, RestaurantProfile profile) {
        if (timings == null || timings.isEmpty()) {
            return List.of();
        }
 
        return timings.stream()
                .map(data -> RestaurantTimings.builder()
                        .openTime(data.getOpenTime())
                        .closeTime(data.getCloseTime())
                        .dayOfWeek(data.getDayOfWeek())
                        .isOpen(data.isOpen())
                        .restaurantProfile(profile)
                        .build())
                .collect(Collectors.toList());
    }
    
    private RestaurantProfileDTO mapToRestaurantProfile(RestaurantProfile save) {
 
    	return RestaurantProfileDTO.builder()
    			.restaurantName(save.getRestaurantName())
    			.phNo(save.getPhNo())
    			.address(save.getAddress())
    			.description(save.getDescription())
    			.timings(save.getRestaurantTimings().stream().map(data->
    						RestaurantTimingDTO.builder()
    						.openTime(data.getOpenTime())
    						.closeTime(data.getCloseTime())
    						.open(data.isOpen())
    						.dayOfWeek(data.getDayOfWeek())
    						
    						.build()
    					).toList())
    			
    			.build();
		
	}
 
}
 
 