package com.wzgai.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.wzgai.DTO.MerchantDTO;
import com.wzgai.Service.RestaurantSearchService;

@RestController
@RequestMapping("/CustomerSearchRestaurants")

public class RestaurantController {
    @Autowired
    private RestaurantSearchService restaurantSearchService;

    // Get all restaurants
    @GetMapping("/GetAllRestaurants")
    public ResponseEntity<?> getAllRestaurants() {
        return ResponseEntity.ok(restaurantSearchService.getAllRestaurants());
    }

    // Get all menu categories (menu names)
    @GetMapping("/GetAllCategories")
    public ResponseEntity<?> getAllMenuCategories() {
        return ResponseEntity.ok(restaurantSearchService.getAllMenuCategories());
    }

    // Search restaurants or food items
    @GetMapping("/searchBarForRestaurantAndMenuItems")
    public ResponseEntity<?> search(@RequestParam("keyword") String keyword) {
        return ResponseEntity.ok(restaurantSearchService.search(keyword));
    }
    
    
    // Get all restaurants with menus and items
    @GetMapping("/GetRestaurantsWithMenusAndItems")
    public ResponseEntity<?> getRestaurantsWithMenusAndItems() {
        return ResponseEntity.ok(restaurantSearchService.getRestaurantsWithMenusAndItems());
    }
    
    // Get specific restaurant details by merchantId
    @GetMapping("/GetRestaurantDetails/{merchantId}")
    public ResponseEntity<?> getRestaurantDetails(@PathVariable Long merchantId) {
        return ResponseEntity.ok(restaurantSearchService.getRestaurantDetailsByMerchantId(merchantId));
    }
    
    
    //Get restaurant details by merchantId
    @GetMapping("/GetRestaurant/Info/{merchantId}")
    public ResponseEntity<?> getRestaurantByMerchantId(@PathVariable Long merchantId) {
        return ResponseEntity.ok(restaurantSearchService.getRestaurantByMerchantId(merchantId));
    }
    
    @PutMapping("/UpdateMerchantInfo/{merchantId}")
    public ResponseEntity<?> updateRestaurantInfo(@PathVariable Long merchantId,
                                                  @RequestBody MerchantDTO dto) {
        return ResponseEntity.ok(restaurantSearchService.updateRestaurantInfo(merchantId, dto));
    }
}
