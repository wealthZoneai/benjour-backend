package com.wzgai.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wzgai.DTO.FoodItemSearchResponseDTO;
import com.wzgai.DTO.MenuItemDTO;
import com.wzgai.Entity.MenuItem;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
  
	
	List<MenuItem> findByMenuId(Long menuId);
	 
    @Query("SELECT new com.wzgai.DTO.MenuItemDTO(mi.id, mi.itemName) FROM MenuItem mi WHERE mi.menu.id = :menuId")
    List<MenuItemDTO> findMenuItemsByMenuId(@Param("menuId") Long menuId);
    
    
    @Query("SELECT mi FROM MenuItem mi WHERE LOWER(mi.itemName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<MenuItem> searchItemsByName(String keyword);

	boolean existsByItemNameIgnoreCaseAndMenuId(String itemName, Long id);

	boolean existsByItemNameIgnoreCaseAndMenuIdAndIdNot(String itemName, Long id, Long itemId);

	@Query("""
		    SELECT new com.wzgai.DTO.FoodItemSearchResponseDTO(
		        mi.menu.id,
		        mi.menu.name,
		        mi.id,
		        mi.itemName,
		        mi.itemDescription,
		        mi.price,
		        mi.imageUrl,
		        mi.available,
		        mi.itemType,
		        mi.preparationTime,
		        mi.discount,
		        mi.ingredients
		    )
		    FROM MenuItem mi
		    WHERE LOWER(mi.itemName) LIKE LOWER(CONCAT('%', :keyword, '%'))
		       OR LOWER(mi.itemDescription) LIKE LOWER(CONCAT('%', :keyword, '%'))
		       OR LOWER(mi.ingredients) LIKE LOWER(CONCAT('%', :keyword, '%'))
		""")
		List<FoodItemSearchResponseDTO> searchMenuItems(String keyword);
 
}