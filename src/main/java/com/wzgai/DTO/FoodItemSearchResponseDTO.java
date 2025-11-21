package com.wzgai.DTO;
 
import java.math.BigDecimal;
 
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FoodItemSearchResponseDTO {
 
		private Long menuId;
		private String menuName;
	 	private Long menuItemId;
	    private String itemName;
	    private String itemDescription;
	    private BigDecimal price;
	    private String imageUrl;
	    private Boolean available ;
	    private String itemType;
	    private Integer preparationTime;
	    private Double discount;
	    private String ingredients;
}
 
 