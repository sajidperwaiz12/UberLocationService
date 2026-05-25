package com.example.UberLocationService.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NearbyDriverRequestDto {
    private Double latitude;
    private Double longitude;
}

