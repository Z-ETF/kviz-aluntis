package com.aluntis.tim_luna.kviz.services.impl;

import com.aluntis.tim_luna.kviz.base.CrudJpaService;
import com.aluntis.tim_luna.kviz.models.entities.UsersEntity;
import com.aluntis.tim_luna.kviz.repositories.UsersEntityRepository;
import com.aluntis.tim_luna.kviz.services.UsersService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class UsersImpl extends CrudJpaService<UsersEntity, Integer> implements UsersService {
    
    public UsersImpl(UsersEntityRepository usersEntityRepository, ModelMapper modelMapper){
        super(usersEntityRepository, UsersEntity.class, modelMapper);
    }
    
}
