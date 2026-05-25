package com.example.UberLocationService.mapper;

import com.example.UberLocationService.dto.DriverLocationDto;
import org.mapstruct.Mapper;
import org.springframework.data.geo.GeoResult;
import org.springframework.data.geo.Point;
import org.springframework.data.redis.connection.RedisGeoCommands;

@Mapper(componentModel = "spring")
public interface DriverLocationMapper {
    default DriverLocationDto toDriverLocationDto(GeoResult<RedisGeoCommands.GeoLocation<String>> result, Point point) {
        return DriverLocationDto
                .builder()
                .driverId(result.getContent().getName())
                .latitude(point.getX())
                .longitude(point.getY())
                .build();
    }
}
