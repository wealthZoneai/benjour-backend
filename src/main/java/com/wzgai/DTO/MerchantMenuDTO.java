package com.wzgai.DTO;
 
import lombok.Builder;

import lombok.Data;

import java.util.List;
 
@Data

@Builder

public class MerchantMenuDTO {

    private Long menuId;

    private Long merchantId;

    private String menuName;

    private String menuDescription;

    private String menuImage;

    private List<MerchantMenuItemDTO> menuItemList;

}

 