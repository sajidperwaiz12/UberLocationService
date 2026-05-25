package com.example.UberLocationService.services;

import com.example.UberLocationService.dto.SaveDriverLocationDto;

public interface LocationService {
    Boolean saveDriverLocation(SaveDriverLocationDto request);
}

