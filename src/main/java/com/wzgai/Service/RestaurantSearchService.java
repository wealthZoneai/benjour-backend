package com.wzgai.Service;
 
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.wzgai.DTO.MerchantDTO;
import com.wzgai.Entity.Merchant;
import com.wzgai.Repository.MenuItemRepository;
import com.wzgai.Repository.MenuRepository;
import com.wzgai.Repository.MerchantRepository;
 
@Service
public class RestaurantSearchService {
 
    @Autowired
    private MerchantRepository merchantRepo;
 
    @Autowired
    private MenuRepository menuRepo;
 
    @Autowired
    private MenuItemRepository menuItemRepo;
 
    // ✅ 1️⃣ Get All Restaurants
    public List<Map<String, Object>> getAllRestaurants() {
        return merchantRepo.findAll().stream()
                .filter(Merchant::isEnabled)
                .map(m -> {
                    Map<String, Object> res = new LinkedHashMap<>();
                    res.put("id", m.getId());
                    res.put("restaurantName", m.getRestaurantName());
                    res.put("location", m.getLocation());
                    res.put("phoneNumber", m.getPhoneNumber());
                    res.put("email", m.getEmail());
                    res.put("latitude", m.getLatitude());
                    res.put("longitude", m.getLongitude());
                    res.put("image", m.getImage());
                    return res;
                })
                .collect(Collectors.toList());
    }
 
    // ✅ 2️⃣ Get All Menu Categories
    public List<Map<String, Object>> getAllMenuCategories() {
        return menuRepo.findAll().stream()
                .map(menu -> {
                    Map<String, Object> map = new LinkedHashMap<>();
                    map.put("id", menu.getId());
                    map.put("name", menu.getName());
                    map.put("description", menu.getDescription());
                    map.put("imageUrl", menu.getImageUrl());
                    return map;
                })
                .collect(Collectors.toList());
    }
 
    // ✅ 3️⃣ Search Restaurants or Food Items
    public Map<String, Object> search(String keyword) {
        String searchKey = keyword.trim().toLowerCase();
 
        // 🔹 Search in restaurants
        List<Map<String, Object>> restaurants = merchantRepo.findAll().stream()
                .filter(m -> (m.getRestaurantName() != null && m.getRestaurantName().toLowerCase().contains(searchKey))
                        || (m.getLocation() != null && m.getLocation().toLowerCase().contains(searchKey)))
                .map(m -> {
                    Map<String, Object> map = new LinkedHashMap<>();
                    map.put("id", m.getId());
                    map.put("restaurantName", m.getRestaurantName());
                    map.put("location", m.getLocation());
                    map.put("phoneNumber", m.getPhoneNumber());
                    map.put("email", m.getEmail());
                    return map;
                }).collect(Collectors.toList());
 
        // 🔹 Search in menu items
        List<Map<String, Object>> foodItems = menuItemRepo.findAll().stream()
                .filter(i -> i.getItemName() != null && i.getItemName().toLowerCase().contains(searchKey))
                .map(i -> {
                    Map<String, Object> map = new LinkedHashMap<>();
                    map.put("id", i.getId());
                    map.put("name", i.getItemName());
                    map.put("price", i.getPrice());
                    map.put("imageUrl", i.getImageUrl());
                    map.put("menuCategory", i.getMenu().getName());
                    map.put("restaurant", i.getMenu().getMerchantProfile().getRestaurantName());
                    return map;
                }).collect(Collectors.toList());
 
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("restaurantsFound", restaurants);
        result.put("foodItemsFound", foodItems);
        result.put("totalRestaurants", restaurants.size());
        result.put("totalFoodItems", foodItems.size());
 
        return result;
    }
 
    // ✅ 4️⃣ Get Restaurants with Menus & Items
    public List<Map<String, Object>> getRestaurantsWithMenusAndItems() {
        return merchantRepo.findAll().stream()
                .filter(Merchant::isEnabled)
                .map(merchant -> {
                    Map<String, Object> restaurantMap = new LinkedHashMap<>();
                    restaurantMap.put("merchantId", merchant.getId());
                    restaurantMap.put("restaurantName", merchant.getRestaurantName());
                    restaurantMap.put("location", merchant.getLocation());
                    restaurantMap.put("phoneNumber", merchant.getPhoneNumber());
                    restaurantMap.put("email", merchant.getEmail());
                    restaurantMap.put("latitude", merchant.getLatitude());
                    restaurantMap.put("longitude", merchant.getLongitude());
                    restaurantMap.put("restaurantImage", merchant.getImage());
 
                    // 🍽️ Menus (categories)
                    List<Map<String, Object>> menusList = merchant.getMenus().stream().map(menu -> {
                        Map<String, Object> menuMap = new LinkedHashMap<>();
                        menuMap.put("menuId", menu.getId());
                        menuMap.put("menuName", menu.getName());
                        menuMap.put("menuDescription", menu.getDescription());
                        menuMap.put("menuImageUrl", menu.getImageUrl());
 
                        // 🥘 Menu Items
                        List<Map<String, Object>> itemsList = menu.getMenuItemList().stream().map(item -> {
                            Map<String, Object> itemMap = new LinkedHashMap<>();
                            itemMap.put("itemId", item.getId());
                            itemMap.put("itemName", item.getItemName());
                            itemMap.put("itemDescription", item.getItemDescription());
                            itemMap.put("itemPrice", item.getPrice());
                            itemMap.put("itemAvailable", item.getAvailable());
                            itemMap.put("itemImageUrl", item.getImageUrl());
                            itemMap.put("ingredients", item.getIngredients());
                            return itemMap;
                        }).collect(Collectors.toList());
 
                        menuMap.put("menuItems", itemsList);
                        return menuMap;
                    }).collect(Collectors.toList());
 
                    restaurantMap.put("menus", menusList);
                    return restaurantMap;
                })
                .collect(Collectors.toList());
    }
 // ✅ 5️⃣ Get Restaurant Details by Merchant ID (with menus & items)
    public Map<String, Object> getRestaurantDetailsByMerchantId(Long merchantId) {
        Merchant merchant = merchantRepo.findById(merchantId)
                .orElseThrow(() -> new RuntimeException("Merchant not found with ID: " + merchantId));
 
        Map<String, Object> restaurantMap = new LinkedHashMap<>();
        restaurantMap.put("merchantId", merchant.getId());
        restaurantMap.put("restaurantName", merchant.getRestaurantName());
        restaurantMap.put("restaurantDescription", merchant.getRestaurantDescription());
        restaurantMap.put("aboutRestaurant", merchant.getAboutRestaurant());
        restaurantMap.put("restaurantRegistrationNumber", merchant.getRestaurantRegistrationNumber());
        restaurantMap.put("location", merchant.getLocation());
        restaurantMap.put("phoneNumber", merchant.getPhoneNumber());
        restaurantMap.put("email", merchant.getEmail());
        restaurantMap.put("image", merchant.getImage());
        restaurantMap.put("latitude", merchant.getLatitude());
        restaurantMap.put("longitude", merchant.getLongitude());
 
        // Include Menus and Items
        List<Map<String, Object>> menusList = merchant.getMenus().stream().map(menu -> {
            Map<String, Object> menuMap = new LinkedHashMap<>();
            menuMap.put("menuId", menu.getId());
            menuMap.put("menuName", menu.getName());
            menuMap.put("menuDescription", menu.getDescription());
            menuMap.put("menuImageUrl", menu.getImageUrl());
 
            List<Map<String, Object>> itemsList = menu.getMenuItemList().stream().map(item -> {
                Map<String, Object> itemMap = new LinkedHashMap<>();
                itemMap.put("itemId", item.getId());
                itemMap.put("itemName", item.getItemName());
                itemMap.put("itemDescription", item.getItemDescription());
                itemMap.put("itemPrice", item.getPrice());
                itemMap.put("itemAvailable", item.getAvailable());
                itemMap.put("itemImageUrl", item.getImageUrl());
                itemMap.put("ingredients", item.getIngredients());
                return itemMap;
            }).collect(Collectors.toList());
 
            menuMap.put("menuItems", itemsList);
            return menuMap;
        }).collect(Collectors.toList());
 
        restaurantMap.put("menus", menusList);
        return restaurantMap;
    }
 
    // ✅ 6️⃣ Get Restaurant Info Only (no menus)
    public MerchantDTO getRestaurantByMerchantId(Long merchantId) {
        Merchant merchant = merchantRepo.findById(merchantId)
                .orElseThrow(() -> new RuntimeException("Merchant not found with id: " + merchantId));
 
        return new MerchantDTO(
                merchant.getId(),
                merchant.getRestaurantName(),
                merchant.getRestaurantDescription(),
                merchant.getRestaurantRegistrationNumber(),
                merchant.getAboutRestaurant(),
                merchant.getLocation(),
                merchant.getPhoneNumber(),
                merchant.getEmail(),
                merchant.getImage(),
                merchant.getLatitude(),
                merchant.getLongitude(),
                merchant.getLastLogin()
        );
    }
 
    // ✅ 7️⃣ Update Restaurant Info
    public MerchantDTO updateRestaurantInfo(Long merchantId, MerchantDTO dto) {
        Merchant merchant = merchantRepo.findById(merchantId)
                .orElseThrow(() -> new RuntimeException("Merchant not found with id: " + merchantId));
 
        if (dto.getRestaurantName() != null) merchant.setRestaurantName(dto.getRestaurantName());
        if (dto.getRestaurantDescription() != null) merchant.setRestaurantDescription(dto.getRestaurantDescription());
        if (dto.getRestaurantRegistrationNumber() != null)
            merchant.setRestaurantRegistrationNumber(dto.getRestaurantRegistrationNumber());
        if (dto.getAboutRestaurant() != null) merchant.setAboutRestaurant(dto.getAboutRestaurant());
        if (dto.getLocation() != null) merchant.setLocation(dto.getLocation());
        if (dto.getPhoneNumber() != null) merchant.setPhoneNumber(dto.getPhoneNumber());
        if (dto.getImage() != null) merchant.setImage(dto.getImage());
        if (dto.getLatitude() != null) merchant.setLatitude(dto.getLatitude());
        if (dto.getLongitude() != null) merchant.setLongitude(dto.getLongitude());
 
        Merchant updated = merchantRepo.save(merchant);
 
        return new MerchantDTO(
                updated.getId(),
                updated.getRestaurantName(),
                updated.getRestaurantDescription(),
                updated.getRestaurantRegistrationNumber(),
                updated.getAboutRestaurant(),
                updated.getLocation(),
                updated.getPhoneNumber(),
                updated.getEmail(),
                updated.getImage(),
                updated.getLatitude(),
                updated.getLongitude(),
                updated.getLastLogin()
        );
    }
}
 
 