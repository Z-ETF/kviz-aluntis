package com.aluntis.tim_luna.kviz.services.impl;

import com.aluntis.tim_luna.kviz.base.CrudJpaService;
import com.aluntis.tim_luna.kviz.models.entities.RolesEntity;
import com.aluntis.tim_luna.kviz.repositories.RolesEntityRepository;
import com.aluntis.tim_luna.kviz.services.RolesService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class RolesImpl extends CrudJpaService<RolesEntity, Integer> implements RolesService {
    
    public RolesImpl(RolesEntityRepository rolesEntityRepository, ModelMapper modelMapper){
        super(rolesEntityRepository, RolesEntity.class, modelMapper);
    }
    
}
