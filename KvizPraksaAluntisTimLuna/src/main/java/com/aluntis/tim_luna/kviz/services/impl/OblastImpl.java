package com.aluntis.tim_luna.kviz.services.impl;

import com.aluntis.tim_luna.kviz.base.CrudJpaService;
import com.aluntis.tim_luna.kviz.models.entities.OblastEntity;
import com.aluntis.tim_luna.kviz.repositories.OblastEntityRepository;
import com.aluntis.tim_luna.kviz.services.OblastService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class OblastImpl extends CrudJpaService<OblastEntity, Integer> implements OblastService {
    
    //private OblastEntityRepository repository;
    
    public OblastImpl(OblastEntityRepository repository, ModelMapper modelMapper) {
        super(repository, OblastEntity.class, modelMapper);
    }
}
