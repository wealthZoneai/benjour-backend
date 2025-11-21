package com.wzgai.Service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.wzgai.DTO.FoodItemSearchResponseDTO;
import com.wzgai.DTO.MerchantMenuItemDTO;
import com.wzgai.Entity.Menu;
import com.wzgai.Entity.MenuItem;
import com.wzgai.Exception.BadRequestException;
import com.wzgai.Exception.ResourceNotFoundException;
import com.wzgai.Repository.MenuItemRepository;
import com.wzgai.Repository.MenuRepository;
import com.wzgai.Util.FileUploadUtility;

@Service
 
public class MenuItemService {

    @Autowired
 
    private MenuItemRepository menuItemRepository;

    @Autowired
 
    private MenuRepository menuRepository;

    @Autowired

    private FileUploadUtility fileUploadUtility;

    @Transactional

    public MerchantMenuItemDTO createMenuItem(

            Long menuId, String itemName, String itemDescription, Double price, Boolean available,

            String itemType, Integer preparationTime, Double discount, String ingredients,

            MultipartFile imageFile) {
 
        Menu menu = menuRepository.findById(menuId)

                .orElseThrow(() -> new ResourceNotFoundException("Menu not found"));
 
        if(  menuItemRepository.existsByItemNameIgnoreCaseAndMenuId(itemName,menu.getId())) {

      	  throw new BadRequestException("menu item already exists");

        }

        MenuItem item = new MenuItem();

        item.setMenu(menu);

        item.setItemName(itemName);

        item.setItemDescription(itemDescription);

        item.setPrice(price != null ? BigDecimal.valueOf(price) : null);

        item.setAvailable(available);

        item.setItemType(itemType);

        item.setPreparationTime(preparationTime);

        item.setDiscount(discount);

        item.setIngredients(ingredients);
 
        if (imageFile != null && !imageFile.isEmpty()) {

            String uploadedUrl = fileUploadUtility.uploadFile(imageFile, "menuItem");

            item.setImageUrl(uploadedUrl);

        }
 
        MenuItem saved = menuItemRepository.save(item);

        return mapToMerchantMenuItemDTO(saved);

    }

    public List<MerchantMenuItemDTO> getAllMenuItems() {
 
        return menuItemRepository.findAll()
 
                .stream()
 
                .map(this::mapToMerchantMenuItemDTO)
 
                .toList();
 
    }

    public List<MerchantMenuItemDTO> getItemsByMenu(Long menuId) {
 
        Menu menu = menuRepository.findById(menuId)
 
                .orElseThrow(() -> new ResourceNotFoundException("Menu not found"));
 
        return menu.getMenuItemList()
 
                .stream()
 
                .map(this::mapToMerchantMenuItemDTO)
 
                .toList();
 
    }

    public MerchantMenuItemDTO getMenuItemById(Long itemId) {
 
        MenuItem item = menuItemRepository.findById(itemId)
 
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found"));
 
        return mapToMerchantMenuItemDTO(item);
 
    }

    @Transactional

    public MerchantMenuItemDTO updateMenuItem(

            Long itemId, String itemName, String itemDescription, Double price, Boolean available,

            String itemType, Integer preparationTime, Double discount, String ingredients,

            MultipartFile imageFile) {
 
        MenuItem existing = menuItemRepository.findById(itemId)

                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found"));
 
        if (itemName != null && menuItemRepository.existsByItemNameIgnoreCaseAndMenuIdAndIdNot(

                itemName, existing.getMenu().getId(), itemId)) {

            throw new BadRequestException("Menu item already exists");

        }

        if (itemName != null) existing.setItemName(itemName);

        if (itemDescription != null) existing.setItemDescription(itemDescription);

        if (price != null) existing.setPrice(BigDecimal.valueOf(price));

        if (available != null) existing.setAvailable(available);

        if (itemType != null) existing.setItemType(itemType);

        if (preparationTime != null) existing.setPreparationTime(preparationTime);

        if (discount != null) existing.setDiscount(discount);

        if (ingredients != null) existing.setIngredients(ingredients);
 
        if (imageFile != null && !imageFile.isEmpty()) {

            String newUrl = fileUploadUtility.replaceFile(imageFile, "menuItem", existing.getImageUrl());

            existing.setImageUrl(newUrl);

        }
 
        MenuItem updated = menuItemRepository.save(existing);

        return mapToMerchantMenuItemDTO(updated);

    }

    @Transactional
 
    public void deleteMenuItem(Long itemId) {
 
        MenuItem item = menuItemRepository.findById(itemId)
 
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found"));
 
        menuItemRepository.delete(item);
 
    }

    // --- Mapper ---
 
    private MerchantMenuItemDTO mapToMerchantMenuItemDTO(MenuItem item) {
 
        return MerchantMenuItemDTO.builder()
 
                .itemId(item.getId())
 
                .itemName(item.getItemName())
 
                .itemDescription(item.getItemDescription())
 
                .itemPrice(item.getPrice())
 
                .itemAvailable(item.getAvailable())
 
                .itemImageUrl(item.getImageUrl())
 
                .ingredients(item.getIngredients())
 
                .menuId(item.getMenu() != null ? item.getMenu().getId() : null)
 
                .menuName(item.getMenu() != null ? item.getMenu().getName() : null)
 
                .build();
 
    }

	public List<FoodItemSearchResponseDTO> getSearchedFoodItems(String keyword) {
		
		if(keyword==null && keyword.trim().isEmpty()) {
			return menuItemRepository.findAll().stream()
						.map(item->FoodItemSearchResponseDTO.builder()
								.menuId(item.getMenu().getId())
								.menuName(item.getMenu().getName())
								.menuItemId(item.getId())
								.itemName(item.getItemName())
								.price(item.getPrice())
								.available(item.getAvailable())
								.imageUrl(item.getImageUrl())
								.ingredients(item.getIngredients())
								.itemDescription(item.getItemDescription())
								.build()
								).toList();
		}
		
		List<FoodItemSearchResponseDTO>responses=menuItemRepository.searchMenuItems(keyword);
		
		return responses;
	}
 

}
 
 