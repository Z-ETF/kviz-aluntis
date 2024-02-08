package com.aluntis.tim_luna.kviz.services.impl;

import com.aluntis.tim_luna.kviz.base.CrudJpaService;
import com.aluntis.tim_luna.kviz.base.GenericJpaService;
import com.aluntis.tim_luna.kviz.models.entities.SpajalicaPitanjeEntity;
import com.aluntis.tim_luna.kviz.repositories.SpajalicaPitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.SpajalicaPitanjeService;
import com.aluntis.tim_luna.kviz.services.UsersService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class SpajalicaPitanjeImpl extends GenericJpaService<SpajalicaPitanjeEntity, Integer> implements SpajalicaPitanjeService {
    
    public SpajalicaPitanjeImpl(SpajalicaPitanjeEntityRepository spajalicaPitanjeEntityRepository, ModelMapper modelMapper, UsersService usersService){
        super(spajalicaPitanjeEntityRepository, SpajalicaPitanjeEntity.class, modelMapper);

    }

}
