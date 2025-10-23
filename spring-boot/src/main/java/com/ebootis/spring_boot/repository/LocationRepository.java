package com.ebootis.spring_boot.repository;

import com.ebootis.spring_boot.model.Location;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocationRepository extends JpaRepository<Location,Integer> {
}
