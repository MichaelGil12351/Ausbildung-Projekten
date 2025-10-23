package com.ebootis.spring_boot.mapper;

import com.ebootis.spring_boot.dto.MovementDTO;
import com.ebootis.spring_boot.model.Movement;

public class MovementMapper implements Mapper<Movement, MovementDTO>{
    @Override
    public MovementDTO toDTO(Movement p_movementEntity) {
        if(p_movementEntity == null) return  null;
        MovementDTO movementDTO = new MovementDTO();
        movementDTO.setQuantity(p_movementEntity.getQuantity());
        return movementDTO;
    }

    @Override
    public Movement toEntity(MovementDTO p_movementDTO) {
       if(p_movementDTO == null ) return  null;
       Movement movement = new Movement();
       movement.setQuantity(p_movementDTO.getQuantity());
       return movement;
    }
}
