package com.wzgai.DTO;
 
import java.math.BigDecimal;
 
import lombok.Builder;

import lombok.Data;
 
@Data

@Builder

public class MerchantMenuItemDTO {

    private Long itemId;

    private String itemName;

    private String itemDescription;

    private BigDecimal itemPrice;

    private Boolean itemAvailable;

    private String itemImageUrl;

    private String ingredients;

    private Long menuId;

    private String menuName;

}

 