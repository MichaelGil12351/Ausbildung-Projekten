package com.ebootis.spring_boot.mapper;

import com.ebootis.spring_boot.dto.StockDTO;
import com.ebootis.spring_boot.model.Stock;

public class StockMapper implements Mapper<Stock, StockDTO> {

    @Override
    public StockDTO toDTO(Stock p_stock) {
        if (p_stock == null) return null;
        StockDTO stockDTO = new StockDTO();
        stockDTO.setQuantity(p_stock.getQuantity());
        return stockDTO;
    }

    @Override
    public Stock toEntity(StockDTO p_stockDTO) {
        if (p_stockDTO == null) return null;
        Stock stock = new Stock();
        stock.setQuantity(p_stockDTO.getQuantity());
        return stock;
    }
}
