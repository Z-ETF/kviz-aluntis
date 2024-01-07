package com.aluntis.tim_luna.kviz.services.impl;

import com.aluntis.tim_luna.kviz.base.CrudJpaService;
import com.aluntis.tim_luna.kviz.models.entities.MultipleChoicePitanjeEntity;
import com.aluntis.tim_luna.kviz.repositories.MultipleChoicePitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.MultipleChoicePitanjeService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;


@Service
@Transactional
public class MultipleChoicePitanjeImpl extends CrudJpaService<MultipleChoicePitanjeEntity, Integer> implements MultipleChoicePitanjeService {
    
    //private final ModelMapper modelMapper;
    //private final MultipleChoicePitanjeEntityRepository repository;
    
    public MultipleChoicePitanjeImpl(ModelMapper modelMapper, MultipleChoicePitanjeEntityRepository repository){
        super(repository, MultipleChoicePitanjeEntity.class, modelMapper);
        //this.modelMapper = modelMapper;
        //this.repository = repository;
    }
    
}
