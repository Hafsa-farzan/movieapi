package com.kmdb.kmdb.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.kmdb.kmdb.exceptionhandling.ResourceNotFoundException;
import com.kmdb.kmdb.services.BaseService;


public abstract class BaseController<T, ID> {

    protected final BaseService<T, ID> service;

    //BASE CONTROLLER CONSTRUCTOR
    public BaseController(BaseService<T, ID> service) {
        this.service = service;
    }

    //GET MAPPING FOR GETTING ALL ENTITYS
    @GetMapping
    @ResponseStatus(code = HttpStatus.OK)
    public List<T> getAll() {
        return service.findAll();
    }

    //GET MAPPING FOR GETTING ENTITY DETAILS BY ID
    @GetMapping("/{id}")
    @ResponseStatus(code = HttpStatus.OK)
    public ResponseEntity<?> getById(@PathVariable ID id) {
        Optional<T> entity = service.findById(id);
        if(!entity.isPresent()) {
            String name = service.getClass().getSimpleName().replace("Service", "");
            throw new ResourceNotFoundException(name + " with id " + id + " is not found.");
        }
        return ResponseEntity.ok().body(entity.get());
    }
    
}
