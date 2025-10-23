package com.ebootis.spring_boot.service.generic;


import com.ebootis.spring_boot.mapper.Mapper;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public abstract class CombinedGenericServiceImpl<E, D, ID> implements CombinedGenericService<E, D, ID> {

    protected final JpaRepository<E, ID> repository;
    protected final Mapper<E, D> mapper;

    public CombinedGenericServiceImpl(JpaRepository<E, ID> repository, Mapper<E, D> mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }


    @Override
    public E create(E entity) {
        return repository.save(entity);
    }

    @Override
    public E update(E entity) {
        return repository.save(entity);
    }

    @Override
    public Optional<E> getById(ID id) {
        return repository.findById(id);
    }

    @Override
    public List<E> getAll() {
        return repository.findAll();
    }

    @Override
    public void deleteById(ID id) {
        repository.deleteById(id);
    }

    // Métodos DTO
    @Override
    public List<D> getAllDTO() {
        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<D> getDTOById(ID id) {
        // Cast seguro de ID a Integer solo si realmente es Integer
        if (id == null) return Optional.empty();
        return repository.findById(id).map(mapper::toDTO);
    }

    @Override
    public D createDTO(D dto) {
        E entity = mapper.toEntity(dto);
        E saved = repository.save(entity);
        return mapper.toDTO(saved);
    }
}

