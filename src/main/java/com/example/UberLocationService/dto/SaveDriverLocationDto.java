package com.example.UberLocationService.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SaveDriverLocationDto {
    private String driverId;
    private Double latitude;
    private Double longitude;
}

