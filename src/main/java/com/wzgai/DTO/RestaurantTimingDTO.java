package com.wzgai.DTO;

import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonProperty;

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
public class RestaurantTimingDTO {
	private Long restaurantTimingId;
    private String dayOfWeek;
    private LocalTime openTime;
    private LocalTime closeTime;
    @JsonProperty("isOpen")
    private boolean open;
}
