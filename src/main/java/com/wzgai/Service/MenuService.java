package com.wzgai.Service;

import java.util.List;

import java.util.Optional;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import org.springframework.web.multipart.MultipartFile;
 
import com.wzgai.DTO.MerchantMenuDTO;

import com.wzgai.DTO.MerchantMenuItemDTO;

import com.wzgai.Entity.Menu;

import com.wzgai.Entity.Merchant;

import com.wzgai.Exception.BadRequestException;

import com.wzgai.Exception.ResourceNotFoundException;

import com.wzgai.Repository.MenuRepository;

import com.wzgai.Repository.MerchantRepository;

import com.wzgai.Util.FileUploadUtility;

@Service

public class MenuService {

    @Autowired

    private MenuRepository menuRepository;

    @Autowired

    private MerchantRepository merchantProfileRepository;

    @Autowired

    private FileUploadUtility fileUploadUtility;

    public MerchantMenuDTO createMenu(String name, Long merchantId, MultipartFile file) {

        Merchant merchant = merchantProfileRepository.findById(merchantId)

                .orElseThrow(() -> new ResourceNotFoundException("Merchant not found"));
 
        if( menuRepository.existsByNameIgnoreCaseAndMerchantProfileId(name, merchantId)) {

      	  throw new BadRequestException("menu already exists");

        }

        Menu menu = new Menu();

        menu.setName(name);

//        menu.setDescription(description);

        menu.setMerchantProfile(merchant);
 
        if (file != null && !file.isEmpty()) {

            String uploadedUrl = fileUploadUtility.uploadFile(file, "menu");

            menu.setImageUrl(uploadedUrl);

        }
 
        Menu saved = menuRepository.save(menu);

        return mapToMerchantMenuDTO(saved);

    }

    public List<MerchantMenuDTO> getAllMenus() {

        List<Menu> menus = menuRepository.findAll();

        if (menus.isEmpty()) {

            throw new ResourceNotFoundException("No menus found");

        }

        return menus.stream().map(this::mapToMerchantMenuDTO).toList();

    }

    public MerchantMenuDTO getMenuById(Long menuId) {

        Menu menu = menuRepository.findById(menuId)

                .orElseThrow(() -> new ResourceNotFoundException("Menu not found"));

        return mapToMerchantMenuDTO(menu);

    }

    public MerchantMenuDTO updateMenu(Long menuId, String name, String description, MultipartFile file) {

        Menu existing = menuRepository.findById(menuId)

                .orElseThrow(() -> new ResourceNotFoundException("Menu not found"));

        if (name != null && menuRepository.existsByNameIgnoreCaseAndMerchantProfileIdAndIdNot(

                name, existing.getMerchantProfile().getId(), menuId)) {

            throw new BadRequestException("Menu already exists for this merchant");

        }


        if (name != null && !name.isBlank()) existing.setName(name);

        if (description != null && !description.isBlank()) existing.setDescription(description);

        if (file != null && !file.isEmpty()) {

            String newUrl = fileUploadUtility.replaceFile(file, "menu", existing.getImageUrl());

            existing.setImageUrl(newUrl);

        }

        Menu updated = menuRepository.save(existing);

        return mapToMerchantMenuDTO(updated);

    }

    public void deleteMenu(Long menuId) {

        Menu menu = menuRepository.findById(menuId)

                .orElseThrow(() -> new ResourceNotFoundException("Menu not found"));

        menuRepository.delete(menu);

    }

    // --- Private mapper ---

    private MerchantMenuDTO mapToMerchantMenuDTO(Menu menu) {

        List<MerchantMenuItemDTO> items = Optional.ofNullable(menu.getMenuItemList())

                .orElse(List.of())

                .stream()

                .map(item -> MerchantMenuItemDTO.builder()

                        .itemId(item.getId())

                        .itemName(item.getItemName())

                        .itemPrice(item.getPrice())

                        .itemDescription(item.getItemDescription())

                        .itemAvailable(item.getAvailable())

                        .itemImageUrl(item.getImageUrl())

                        .menuId(menu.getId())

                        .menuName(menu.getName())

                        .build())

                .toList();

        Long merchantId = Optional.ofNullable(menu.getMerchantProfile())

                .map(Merchant::getId)

                .orElse(null);

        return MerchantMenuDTO.builder()

                .menuId(menu.getId())

                .merchantId(merchantId)

                .menuName(menu.getName())

                .menuDescription(menu.getDescription())

                .menuImage(menu.getImageUrl())

                .menuItemList(items)

                .build();

    }

}

 