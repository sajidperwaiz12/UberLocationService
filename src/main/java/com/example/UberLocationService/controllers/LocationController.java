package com.example.UberLocationService.controllers;

import com.example.UberLocationService.dto.SaveDriverLocationDto;
import com.example.UberLocationService.services.LocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/location")
@RequiredArgsConstructor
public class LocationController {
    private LocationService locationService;

    @PostMapping("/drivers")
    public ResponseEntity<?> saveDriverLocation(@RequestBody SaveDriverLocationDto request) {
        try {
            Boolean response = locationService.saveDriverLocation(request);
            return new  ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (Exception e) {
            return new  ResponseEntity<>(false, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}

