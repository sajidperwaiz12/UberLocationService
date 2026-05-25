package com.example.UberLocationService.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateDriverLocationDto {
    @NotNull
    private String driverId;

    @NotNull
    private Double latitude;

    @NotNull
    private Double longitude;
}

