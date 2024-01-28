package com.aluntis.tim_luna.kviz.base;

import com.aluntis.tim_luna.kviz.exceptions.ConflictException;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.questions.TrueFalsePitanjeAnswer;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.io.Serializable;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

public interface CrudService<ID extends Serializable> {
    
//CREATE
    <T, U> T insert(U object, Class<T> resultDtoClass) throws ConflictException, SQLIntegrityConstraintViolationException;
//READ
    <T> List<T> findAll(Class<T> resultDtoClass);
    <T> T findById(ID id, Class<T> resultDtoClass) throws NotFoundException;
//UPDATE
    <T, U> T update(ID id, U object, Class<T> resultDtoClass) throws ConflictException, SQLIntegrityConstraintViolationException;
//DELETE
    void delete(ID id) throws NotFoundException;
}
