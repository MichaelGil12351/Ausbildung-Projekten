package com.ebootis.spring_boot.service.process;

import com.ebootis.spring_boot.dto.ProcessDTO;

import java.util.List;

public interface ProcessService {
    ProcessDTO createProcess(ProcessDTO p_movement);
    List<ProcessDTO> getListProcess();
}
