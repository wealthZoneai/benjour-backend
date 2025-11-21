package com.wzgai.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wzgai.DTO.MenuDTO;
import com.wzgai.Entity.Menu;

public interface MenuRepository extends JpaRepository<Menu, Long> {
    
	@Query("SELECT m FROM Menu m WHERE LOWER(m.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Menu> searchMenusByName(String keyword);
	
	@Query("SELECT new com.wzgai.DTO.MenuDTO(m.id, m.name, m.description, m.imageUrl) FROM Menu m WHERE m.merchantProfile.id = :merchantId")
	List<MenuDTO> findByMerchantProfileId(@Param("merchantId") Long merchantId);

	boolean existsByNameIgnoreCaseAndMerchantProfileId(String name, Long merchantId);

	boolean existsByNameIgnoreCaseAndMerchantProfileIdAndIdNot(String name, Long id, Long menuId);
}