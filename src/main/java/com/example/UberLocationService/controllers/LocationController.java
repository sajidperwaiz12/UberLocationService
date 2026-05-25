package com.example.UberLocationService.controllers;

import com.example.UberLocationService.dto.DriverLocationDto;
import com.example.UberLocationService.dto.NearbyDriverRequestDto;
import com.example.UberLocationService.dto.SaveDriverLocationDto;
import com.example.UberLocationService.dto.UpdateDriverLocationDto;
import com.example.UberLocationService.services.LocationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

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

    @PostMapping("/nearby/drivers")
    public ResponseEntity<List<DriverLocationDto>> getNearbyDrivers(@RequestBody NearbyDriverRequestDto request) {
        try {
            List<DriverLocationDto> drivers = locationService.getNearbyDrivers(request);
            return ResponseEntity.ok().body(drivers);
        } catch (Exception e) {
            return new ResponseEntity<>(new ArrayList<DriverLocationDto>(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/drivers/{driverId}")
    public ResponseEntity<Boolean> removeDriverLocation(@PathVariable("driverId") Long driverId) {
        try {
            Boolean removed = locationService.removeDriverLocation(driverId);
            return  ResponseEntity.ok().body(removed);
        } catch (Exception e) {
            return new ResponseEntity<>(false, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/drivers/update")
    public ResponseEntity<Boolean> updateDriverLocation(@Valid @RequestBody UpdateDriverLocationDto request) {
        try {
            Boolean response = locationService.updateDriverLocation(request);
            return ResponseEntity.ok().body(response);
        } catch (Exception e) {
            return new ResponseEntity<>(false, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}

