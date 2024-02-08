package com.aluntis.tim_luna.kviz.services.impl;

import com.aluntis.tim_luna.kviz.base.GenericJpaService;
import com.aluntis.tim_luna.kviz.models.entities.MultipleChoicePitanjeEntity;
import com.aluntis.tim_luna.kviz.repositories.MultipleChoicePitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.MultipleChoicePitanjeService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class MultipleChoicePitanjeImpl extends GenericJpaService<MultipleChoicePitanjeEntity, Integer> implements MultipleChoicePitanjeService{
    
    public MultipleChoicePitanjeImpl(MultipleChoicePitanjeEntityRepository multipleChoicePitanjeEntityRepository, ModelMapper modelMapper) {
        super(multipleChoicePitanjeEntityRepository, MultipleChoicePitanjeEntity.class, modelMapper);
    }

}