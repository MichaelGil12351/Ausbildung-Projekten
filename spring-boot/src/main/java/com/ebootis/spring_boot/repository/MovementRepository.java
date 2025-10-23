package com.ebootis.spring_boot.repository;

import com.ebootis.spring_boot.model.Movement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovementRepository extends JpaRepository<Movement,Integer> {
}
