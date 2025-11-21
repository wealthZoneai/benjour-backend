package com.wzgai.Service;

import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
 
import com.wzgai.DTO.MenuDTO;

import com.wzgai.DTO.MenuItemDTO;

import com.wzgai.DTO.RestaurantDTO;

import com.wzgai.Repository.MenuItemRepository;

import com.wzgai.Repository.MenuRepository;

import com.wzgai.Repository.MerchantRepository;

@Service
 
public class CustomerRestaurantDistanceService {

    @Autowired
 
    private MerchantRepository merchantRepository;

    @Autowired
 
    private MenuRepository menuRepository;

    @Autowired
 
    private MenuItemRepository menuItemRepository;

    public List<RestaurantDTO> getNearestRestaurants(double userLat, double userLon, Double maxDistance) {
 
        double maxDist = (maxDistance != null) ? maxDistance : 5000;

        // Fetch restaurants
 
        List<RestaurantDTO> restaurants = merchantRepository.findNearestRestaurants(userLat, userLon, maxDist);

        // For each restaurant, fetch menus and menu items
 
        for (RestaurantDTO restaurant : restaurants) {
 
            List<MenuDTO> menus = menuRepository.findByMerchantProfileId(restaurant.getMerchantId());
 
            for (MenuDTO menu : menus) {
 
                List<MenuItemDTO> items = menuItemRepository.findMenuItemsByMenuId(menu.getId());
 
                menu.setMenuItems(items);
 
            }
 
            restaurant.setMenus(menus);
 
        }

        return restaurants;
 
    }
 
}
 
 