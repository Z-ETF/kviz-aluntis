package com.aluntis.tim_luna.kviz.base;

import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;

import java.io.Serializable;
import java.util.List;

public interface GenericService<ID extends Serializable> extends CrudService<ID>{
    
    //READ ALL
    <T> List<T> findAllPitanjaByOblastId(ID id, Class<T> resultDtoClass) throws NotFoundException;
    
}
