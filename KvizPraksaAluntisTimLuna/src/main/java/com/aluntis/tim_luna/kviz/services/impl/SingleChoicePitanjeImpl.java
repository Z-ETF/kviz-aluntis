package com.aluntis.tim_luna.kviz.services.impl;

import com.aluntis.tim_luna.kviz.base.CrudJpaService;
import com.aluntis.tim_luna.kviz.models.entities.SingleChoicePitanjeEntity;
import com.aluntis.tim_luna.kviz.repositories.SingleChoicePitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.SingleChoicePitanjeService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class SingleChoicePitanjeImpl extends CrudJpaService<SingleChoicePitanjeEntity, Integer> implements SingleChoicePitanjeService {
    
    public SingleChoicePitanjeImpl(SingleChoicePitanjeEntityRepository singleChoicePitanjeEntityRepository, ModelMapper modelMapper){
        super(singleChoicePitanjeEntityRepository, SingleChoicePitanjeEntity.class, modelMapper);
    }
}
