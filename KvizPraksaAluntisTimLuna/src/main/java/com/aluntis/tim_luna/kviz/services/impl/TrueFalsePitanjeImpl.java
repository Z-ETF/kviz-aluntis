package com.aluntis.tim_luna.kviz.services.impl;

import com.aluntis.tim_luna.kviz.base.CrudJpaService;
import com.aluntis.tim_luna.kviz.base.GenericJpaService;
import com.aluntis.tim_luna.kviz.models.entities.TrueFalsePitanjeEntity;
import com.aluntis.tim_luna.kviz.repositories.TrueFalsePitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.TrueFalsePitanjeService;
import com.aluntis.tim_luna.kviz.services.UsersService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class TrueFalsePitanjeImpl extends GenericJpaService<TrueFalsePitanjeEntity, Integer> implements TrueFalsePitanjeService {
    
    public TrueFalsePitanjeImpl(TrueFalsePitanjeEntityRepository trueFalsePitanjeEntityRepository, ModelMapper modelMapper, UsersService usersService){
        super(trueFalsePitanjeEntityRepository, TrueFalsePitanjeEntity.class, modelMapper);
    }

}
