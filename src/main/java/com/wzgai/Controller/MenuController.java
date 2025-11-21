package com.wzgai.Controller;

import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.MediaType;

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
 
import com.wzgai.DTO.MerchantMenuDTO;

import com.wzgai.Entity.Menu;

import com.wzgai.Service.MenuService;

@RestController
 
@RequestMapping("/Merchant")
 
public class MenuController {

    @Autowired
 
    MenuService menuService;

    @PostMapping(value="{merchantId}/addMenu", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)

    public ResponseEntity<?> createMenu(

            @PathVariable("merchantId") Long merchantId,

            @RequestParam("name") String name,

//            @RequestParam("description") String description,

            @RequestParam(value = "image", required = false) MultipartFile imageFile) {
 
        MerchantMenuDTO createdMenu = menuService.createMenu(name,  merchantId, imageFile);

        return ResponseEntity.ok(createdMenu);

    }
 
    @GetMapping("/getAllMenu")
 
    public ResponseEntity<?>getAllMenus(){
 
    	List<MerchantMenuDTO> allMenus = menuService.getAllMenus();
 
    	return ResponseEntity.ok(allMenus);
 
    }
 
    @GetMapping("/getById")
 
	public ResponseEntity<MerchantMenuDTO>getMenuById(@RequestParam Long menuId){
 
		MerchantMenuDTO menuResponseDTO = menuService.getMenuById(menuId);
 
		return ResponseEntity.ok(menuResponseDTO);
 
	}
 
    @PutMapping(value = "/{menuId}/updateMenu", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)

    public ResponseEntity<?> updateMenu(

            @PathVariable Long menuId,

            @RequestParam(value = "name", required = false) String name,

            @RequestParam(value = "description", required = false) String description,

            @RequestParam(value = "image", required = false) MultipartFile imageFile) {
 
        MerchantMenuDTO updatedMenu = menuService.updateMenu(menuId, name, description, imageFile);

        return ResponseEntity.ok(updatedMenu);

    }

 
    @DeleteMapping("/{menuId}/deleteMenu")
 
    public ResponseEntity<?> deleteMenu(@PathVariable Long menuId) {
 
        menuService.deleteMenu(menuId);
 
        return ResponseEntity.ok("Menu deleted successfully");
 
    }

}
 
 