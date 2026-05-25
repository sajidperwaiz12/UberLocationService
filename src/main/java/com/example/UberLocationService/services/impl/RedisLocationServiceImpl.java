package com.example.UberLocationService.services.impl;

import com.example.UberLocationService.dto.DriverLocationDto;
import com.example.UberLocationService.dto.NearbyDriverRequestDto;
import com.example.UberLocationService.dto.SaveDriverLocationDto;
import com.example.UberLocationService.dto.UpdateDriverLocationDto;
import com.example.UberLocationService.mapper.DriverLocationMapper;
import com.example.UberLocationService.services.LocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.geo.*;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.GeoOperations;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RedisLocationServiceImpl implements LocationService {
    private final StringRedisTemplate stringRedisTemplate;
    private static final String DRIVER_GEO_OPS_KEY = "drivers";
    private static final Double SEARCH_RADIUS = 5.0;
    private final DriverLocationMapper driverLocationMapper;

    @Override
    public Boolean saveDriverLocation(SaveDriverLocationDto request) {
        GeoOperations<String, String> geoOps = stringRedisTemplate.opsForGeo();
        geoOps.add(
                DRIVER_GEO_OPS_KEY,
                new RedisGeoCommands.GeoLocation<>(
                        request.getDriverId(),
                        new Point(
                                request.getLongitude(),
                                request.getLatitude()
                        )
                )
        );
        return true;
    }

    @Override
    public List<DriverLocationDto> getNearbyDrivers(NearbyDriverRequestDto request) {
        GeoOperations<String, String> geoOps = stringRedisTemplate.opsForGeo();
        Distance radius = new Distance(SEARCH_RADIUS, Metrics.KILOMETERS);
        Circle within = new Circle(new Point(request.getLongitude(), request.getLatitude()), radius);
        GeoResults<RedisGeoCommands.GeoLocation<String>> results = geoOps.radius(
                DRIVER_GEO_OPS_KEY,
                within,
                RedisGeoCommands.GeoRadiusCommandArgs
                        .newGeoRadiusArgs()
                        .includeCoordinates()
                        .includeDistance()
        );
        List<DriverLocationDto> drivers = new ArrayList<>();
        if (results == null) {
            return drivers;
        }
        for (GeoResult<RedisGeoCommands.GeoLocation<String>> geoResult : results) {
            Point point = geoResult.getContent().getPoint();
            DriverLocationDto driverLocation = driverLocationMapper.toDriverLocationDto(geoResult, point);
            drivers.add(driverLocation);
        }
        return drivers;
    }

    @Override
    public Boolean removeDriverLocation(Long driverId) {
        stringRedisTemplate.opsForGeo()
                .remove(
                        DRIVER_GEO_OPS_KEY,
                        driverId.toString()
                );
        return true;
    }

    @Override
    public Boolean updateDriverLocation(UpdateDriverLocationDto request) {
        GeoOperations<String, String> geoOps = stringRedisTemplate.opsForGeo();
        geoOps.add(
                DRIVER_GEO_OPS_KEY,
                new RedisGeoCommands.GeoLocation<>(
                        request.getDriverId(),
                        new Point(
                                request.getLongitude(),
                                request.getLatitude()
                        )
                )
        );
        return true;
    }
}

