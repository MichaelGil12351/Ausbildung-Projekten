package com.ebootis.spring_boot.service.movement;

import com.ebootis.spring_boot.dto.MovementDTO;
import com.ebootis.spring_boot.model.Movement;

import java.util.List;

public interface MovementService {
    MovementDTO createMovement(MovementDTO p_movement);
    List<MovementDTO> getAllMovement();
}
