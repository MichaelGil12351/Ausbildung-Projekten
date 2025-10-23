package com.ebootis.spring_boot.dto;

import com.ebootis.spring_boot.model.Stock;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class StockDTO {
    private Integer id;
    private Integer quantity;

    public StockDTO(Stock p_stock) {
        this.id = p_stock.getId();
        this.quantity = p_stock.getQuantity();
    }
}
