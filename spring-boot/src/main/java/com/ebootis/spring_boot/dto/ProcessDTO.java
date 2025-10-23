package com.ebootis.spring_boot.dto;

import com.ebootis.spring_boot.model.Process;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public class ProcessDTO {

    private Integer id;
    private String typ;
    private String status;
    private LocalDate datum;

    public ProcessDTO(Process p_process) {
        this.id = p_process.getId();
        this.typ = p_process.getType();
        this.status = p_process.getStatus();
        this.datum = p_process.getDate();
    }
}
