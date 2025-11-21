package com.wzgai.DTO;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DeliveryBoyProfileDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String primaryMobile;
    private Boolean activeStatus;
}
