package com.aluntis.tim_luna.kviz.services.impl;

import com.aluntis.tim_luna.kviz.base.CrudJpaService;
import com.aluntis.tim_luna.kviz.models.entities.SpajalicaPitanjeEntity;
import com.aluntis.tim_luna.kviz.repositories.SpajalicaPitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.SpajalicaPitanjeService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class SpajalicaPitanjeImpl extends CrudJpaService<SpajalicaPitanjeEntity, Integer> implements SpajalicaPitanjeService {
    
    public SpajalicaPitanjeImpl(SpajalicaPitanjeEntityRepository repository, ModelMapper modelMapper){
        super(repository, SpajalicaPitanjeEntity.class, modelMapper);
    }
}
