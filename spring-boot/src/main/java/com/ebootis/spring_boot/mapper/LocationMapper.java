package com.ebootis.spring_boot.mapper;

import com.ebootis.spring_boot.dto.LocationDTO;
import com.ebootis.spring_boot.model.Location;

public class LocationMapper implements Mapper<Location, LocationDTO>{

    @Override
    public LocationDTO toDTO(Location p_locationEntity) {
        if (p_locationEntity == null) return null;
        LocationDTO locationDTO = new LocationDTO();
        locationDTO.setDescription(p_locationEntity.getDescription());
        locationDTO.setMaxCapacity(p_locationEntity.getMaxCapacity());
        return locationDTO;
    }

    @Override
    public Location toEntity(LocationDTO p_locationDTO) {
        if (p_locationDTO == null) return null;
        Location location = new Location();
        location.setDescription(p_locationDTO.getDescription());
        location.setMaxCapacity(p_locationDTO.getMaxCapacity());
        return location;
    }
}
