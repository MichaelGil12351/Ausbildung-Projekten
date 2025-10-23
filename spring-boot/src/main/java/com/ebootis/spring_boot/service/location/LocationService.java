package com.ebootis.spring_boot.service.location;

import com.ebootis.spring_boot.dto.LocationDTO;

import java.util.List;

public interface LocationService {
    LocationDTO createLocation(LocationDTO p_location);
    List<LocationDTO> listLocation();
}
