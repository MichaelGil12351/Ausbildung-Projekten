package com.ebootis.spring_boot.mapper;

public interface Mapper<Entity, DTO> {
    DTO toDTO(Entity entity);
    Entity toEntity(DTO dto);
}
