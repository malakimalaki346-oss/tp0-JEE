package com.malak.dao;

import java.util.List;
import java.util.Optional;

public interface Repository<T, K> {

    T save(T entity);
    T update(T entity);
    Optional<T> findById(K id);
    List<T> findAll();
    void delete(K id);
    void deleteEntity(T entity);
    long count();
    boolean exists(K id);
}