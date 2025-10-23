package com.ebootis.spring_boot.dto;

import com.ebootis.spring_boot.model.Location;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class LocationDTO {

    private Integer id;
    private Integer maxCapacity;
    private String description;

    public LocationDTO(Location p_location) {
        this.id = p_location.getId();
        this.maxCapacity = p_location.getMaxCapacity();
        this.description = p_location.getDescription();
    }
}
