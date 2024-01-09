package com.aluntis.tim_luna.kviz.services.impl;

import com.aluntis.tim_luna.kviz.base.CrudJpaService;
import com.aluntis.tim_luna.kviz.models.TrueFalsePitanje;
import com.aluntis.tim_luna.kviz.models.entities.TrueFalsePitanjeEntity;
import com.aluntis.tim_luna.kviz.repositories.TrueFalsePitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.TrueFalsePitanjeService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TrueFalsePitanjeImpl extends CrudJpaService<TrueFalsePitanjeEntity, Integer> implements TrueFalsePitanjeService {
    
    private final ModelMapper modelMapper;
    private final TrueFalsePitanjeEntityRepository trueFalsePitanjeEntityRepository;
    
    public TrueFalsePitanjeImpl(TrueFalsePitanjeEntityRepository trueFalsePitanjeEntityRepository, ModelMapper modelMapper){
        super(trueFalsePitanjeEntityRepository, TrueFalsePitanjeEntity.class, modelMapper);
        this.trueFalsePitanjeEntityRepository = trueFalsePitanjeEntityRepository;
        this.modelMapper = modelMapper;
    }
    
    @Override
    public List<TrueFalsePitanje> getAllTrueFalsePitanjeByOblastId(Integer id) {
        return trueFalsePitanjeEntityRepository.getAllByOblast_Id(id)
                .stream()
                .map(trueFalsePitanjeEntity -> modelMapper.map(trueFalsePitanjeEntity, TrueFalsePitanje.class))
                .collect(Collectors.toList());
    }
}
