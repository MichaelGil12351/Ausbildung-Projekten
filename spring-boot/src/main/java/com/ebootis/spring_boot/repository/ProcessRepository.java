package com.ebootis.spring_boot.repository;

import com.ebootis.spring_boot.model.Process;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcessRepository extends JpaRepository<Process,Integer> {
}
