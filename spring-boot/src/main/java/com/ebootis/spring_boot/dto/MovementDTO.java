package com.ebootis.spring_boot.dto;

import com.ebootis.spring_boot.model.Movement;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MovementDTO {


    private Integer id;
    private Integer quantity;

    public MovementDTO(Movement p_movement) {
        this.id = p_movement.getId();
        this.quantity = p_movement.getQuantity();
    }
}
