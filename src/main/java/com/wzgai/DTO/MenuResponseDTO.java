package com.wzgai.DTO;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class MenuResponseDTO {

	private Long merchantId;
	private Long menuId;
	private String menuName;
    private String menuDescription;
    private String menuImage;
    List<MenuItemDTO> menuItemList;
}
