package com.it342G02.service;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeanWrapperImpl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public abstract class AbstractCrudService<T> {

    private final JpaRepository<T, Integer> repository;
    private final String idProperty;
    private final String resourceName;

    public AbstractCrudService(JpaRepository<T, Integer> repository, String idProperty, String resourceName) {
        this.repository = repository;
        this.idProperty = idProperty;
        this.resourceName = resourceName;
    }

    public List<T> getAll() {
        return repository.findAll();
    }

    public T getById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, resourceName + " " + id + " not found"));
    }

    public T create(T entity) {
        new BeanWrapperImpl(entity).setPropertyValue(idProperty, null);
        return repository.save(entity);
    }

    public T update(int id, T entity) {
        T existing = getById(id);
        BeanUtils.copyProperties(entity, existing, idProperty);
        return repository.save(existing);
    }

    public void delete(int id) {
        getById(id);
        repository.deleteById(id);
    }
}