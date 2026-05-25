package com.example.UberLocationService.services;

import com.example.UberLocationService.dto.DriverLocationDto;
import com.example.UberLocationService.dto.NearbyDriverRequestDto;
import com.example.UberLocationService.dto.SaveDriverLocationDto;
import com.example.UberLocationService.dto.UpdateDriverLocationDto;
import jakarta.validation.Valid;

import java.util.List;

public interface LocationService {
    Boolean saveDriverLocation(SaveDriverLocationDto request);

    List<DriverLocationDto> getNearbyDrivers(NearbyDriverRequestDto request);

    Boolean removeDriverLocation(Long driverId);

    Boolean updateDriverLocation(@Valid UpdateDriverLocationDto request);
}

