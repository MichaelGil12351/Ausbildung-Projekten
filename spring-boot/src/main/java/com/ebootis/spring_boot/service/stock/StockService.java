package com.ebootis.spring_boot.service.stock;

import com.ebootis.spring_boot.dto.ProcessDTO;
import com.ebootis.spring_boot.dto.StockDTO;

import java.util.List;

public interface StockService {
    StockDTO createStock(ProcessDTO p_movement);
    List<StockDTO> getAllSTock();
}
