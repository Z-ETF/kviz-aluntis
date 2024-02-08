package com.aluntis.tim_luna.kviz.base;

import com.aluntis.tim_luna.kviz.exceptions.BadRequestException;
import com.aluntis.tim_luna.kviz.exceptions.ConflictException;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.TrueFalsePitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.TrueFalsePitanjeQuestion;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

public abstract class CrudController<ID extends Serializable, REQ, RESP> {
    
    private final Class<RESP> respClass;
    private final CrudService<ID> crudService;

    
    protected CrudController(CrudService<ID> crudService, Class<RESP> respClass){
        this.crudService = crudService;
        this.respClass = respClass;
    }
    
//CREATE
    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public RESP insert(@RequestBody REQ object) throws NotFoundException, BadRequestException, ConflictException, SQLIntegrityConstraintViolationException {
            return crudService.insert(object, respClass);
    }
//READ
    @GetMapping("/{id}")
    public RESP findByID(@PathVariable ID id) throws NotFoundException{
        return crudService.findById(id, respClass);
    }
    
    @GetMapping("/all")
    public List<RESP> findAll(){
        return crudService.findAll(respClass);
    }
    

//UPDATE
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public RESP update(@PathVariable ID id, @RequestBody REQ object) throws NotFoundException, BadRequestException, ConflictException, SQLIntegrityConstraintViolationException {
        return crudService.update(id, object, respClass);
    }
    
//DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable ID id){
        crudService.delete(id);
    }
    
    
}
