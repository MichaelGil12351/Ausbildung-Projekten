package com.ebootis.spring_boot.mapper;

import com.ebootis.spring_boot.dto.ProcessDTO;
import com.ebootis.spring_boot.model.Process;

public class ProcessMapper implements Mapper<Process, ProcessDTO>{
    @Override
    public ProcessDTO toDTO(Process p_processEntity) {
        if(p_processEntity==null) return null;
        ProcessDTO processDTO = new ProcessDTO();
        processDTO.setDatum(p_processEntity.getDate());
        processDTO.setTyp(p_processEntity.getType());
        processDTO.setStatus(p_processEntity.getStatus());
        return processDTO;
    }

    @Override
    public Process toEntity(ProcessDTO p_processDTO) {
        if(p_processDTO == null) return  null;
        Process process = new Process();
        process.setDate(p_processDTO.getDatum());
        process.setType(p_processDTO.getTyp());
        process.setStatus(p_processDTO.getStatus());
        return process;

    }
}
