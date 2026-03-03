package com.kmdb.kmdb.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.kmdb.kmdb.repository.BaseRepository;

// @Service is a layer of your application responsible for carrying out business logic 
//and encapsulating the application's functionality.
//ABSTRACT CLASS FOR SERVICE
@Service
public abstract class BaseService<T, ID> {

    //DEPENDENCY INJECTION
    protected BaseRepository<T, ID> repository;

    //BASE SERVICE CONSTRUCTOR
    public BaseService(BaseRepository<T, ID> repository) {
        this.repository = repository;
    }
    
    //GENERIC TYPE FIND ALL ENTITYS
    public List<T> findAll() {
        return repository.findAll();
    }

    //GENERIC TYPE FIND ALL ENTITYS BY ID
    public Optional<T> findById(ID id) {
        return repository.findById(id);
    }

    //GENERIC TYPE SAVE ENTITY
    public T save(T entity) {
        return repository.save(entity);
    }

    //GENERIC TYPE DELETE ENTITY BY ID
    public void deleteById(ID id) {
        repository.deleteById(id);
    }

}
