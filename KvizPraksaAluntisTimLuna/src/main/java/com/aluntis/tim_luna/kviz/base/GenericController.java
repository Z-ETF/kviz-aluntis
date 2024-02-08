package com.aluntis.tim_luna.kviz.base;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.io.Serializable;
import java.util.List;

public abstract class GenericController<ID extends Serializable, REQ, RESP> extends CrudController<ID, REQ, RESP> {
    
    private final Class<RESP> respClass;
    private final GenericService<ID> genericService;
    
    protected GenericController(GenericService<ID> genericService, Class<RESP> respClass) {
        super(genericService, respClass);
        this.respClass = respClass;
        this.genericService = genericService;
    }
    
    //READ
    @GetMapping("/oblast/{id}")
    public List<RESP> findAllByOblastId(@PathVariable ID id){
        return genericService.findAllPitanjaByOblastId(id, respClass);
    }
    
    
}
