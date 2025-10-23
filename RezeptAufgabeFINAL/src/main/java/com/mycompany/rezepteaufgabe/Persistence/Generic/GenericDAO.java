package com.mycompany.rezepteaufgabe.Persistence.Generic;

import java.util.List;

//public interface GenericDAO<T extends GenericEntity> {

public interface GenericDAO<T> {
    void create(T entity);
    void edit(T entity) throws Exception;
    void delete(long id) throws Exception;
    T find(long id);
    List<T> findAll();
    int getCount();
}