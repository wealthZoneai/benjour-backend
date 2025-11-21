package com.wzgai.Controller;

import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.DeleteMapping;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.multipart.MultipartFile;
 
import com.wzgai.DTO.MerchantMenuItemDTO;

import com.wzgai.Entity.MenuItem;

import com.wzgai.Service.MenuItemService;

@RestController
 
@RequestMapping("/Merchant/menuItem")
 
public class MenuItemController {

    @Autowired
 
    private MenuItemService menuItemService;

 
 
    @PostMapping("/{menuId}/add")

    public ResponseEntity<?> addMenuItem(

            @PathVariable Long menuId,

            @RequestParam String itemName,

            @RequestParam(required = false) String itemDescription,

            @RequestParam Double price,

            @RequestParam(required = false) Boolean available,

            @RequestParam(required = false) String itemType,

            @RequestParam(required = false) Integer preparationTime,

            @RequestParam(required = false) Double discount,

            @RequestParam(required = false) String ingredients,

            @RequestParam(required = false) MultipartFile imageFile) {
 
        MerchantMenuItemDTO response = menuItemService.createMenuItem(

                menuId, itemName, itemDescription, price, available,

                itemType, preparationTime, discount, ingredients, imageFile);
 
        return ResponseEntity.ok(response);

    }

 
    @GetMapping("/getAll")
 
    public ResponseEntity<List<?>> getAllMenuItems() {
 
        List<MerchantMenuItemDTO> allMenuItems = menuItemService.getAllMenuItems();
 
        return ResponseEntity.ok(allMenuItems);
 
    }

 
    @GetMapping("/getByMenu/{menuId}")
 
    public ResponseEntity<List<?>> getItemsByMenu(@PathVariable Long menuId) {
 
       List<MerchantMenuItemDTO> itemsByMenu = menuItemService.getItemsByMenu(menuId);
 
        return ResponseEntity.ok(itemsByMenu);
 
    }

 
    @GetMapping("/getById/{itemId}")
 
    public ResponseEntity<MerchantMenuItemDTO> getMenuItemById(@PathVariable Long itemId) {
 
        MerchantMenuItemDTO item = menuItemService.getMenuItemById(itemId);
 
        return ResponseEntity.ok(item);
 
    }

 
    @PutMapping("/update/{itemId}")

    public ResponseEntity<?> updateMenuItem(

            @PathVariable Long itemId,

            @RequestParam(required = false) String itemName,

            @RequestParam(required = false) String itemDescription,

            @RequestParam(required = false) Double price,

            @RequestParam(required = false) Boolean available,

            @RequestParam(required = false) String itemType,

            @RequestParam(required = false) Integer preparationTime,

            @RequestParam(required = false) Double discount,

            @RequestParam(required = false) String ingredients,

            @RequestParam(required = false) MultipartFile imageFile) {
 
        MerchantMenuItemDTO response = menuItemService.updateMenuItem(

                itemId, itemName, itemDescription, price, available,

                itemType, preparationTime, discount, ingredients, imageFile);
 
        return ResponseEntity.ok(response);

    }

 
    @DeleteMapping("/delete/{itemId}")
 
    public ResponseEntity<?> deleteMenuItem(@PathVariable Long itemId) {
 
        menuItemService.deleteMenuItem(itemId);
 
        return ResponseEntity.ok("Menu item deleted successfully");
 
    }
 
}
 
 