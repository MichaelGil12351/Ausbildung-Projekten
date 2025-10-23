package com.ebootis.spring_boot.repository;

import com.ebootis.spring_boot.model.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockRepository extends JpaRepository<Stock,Integer> {
}
