package com.example.UberLocationService.services.impl;

import com.example.UberLocationService.dto.SaveDriverLocationDto;
import com.example.UberLocationService.services.LocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.geo.Point;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.GeoOperations;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RedisLocationServiceImpl implements LocationService {
    private final StringRedisTemplate stringRedisTemplate;
    private static final String DRIVER_GEO_OPS_KEY = "drivers";
    private static final Double SEARCH_RADIUS = 5.0;

    @Override
    public Boolean saveDriverLocation(SaveDriverLocationDto request) {
        GeoOperations<String, String> geoOps = stringRedisTemplate.opsForGeo();
        geoOps.add(
                DRIVER_GEO_OPS_KEY,
                new RedisGeoCommands.GeoLocation<>(
                        request.getDriverId(),
                        new Point(
                                request.getLatitude(),
                                request.getLongitude()
                        )
                )
        );
        return true;
    }
}

