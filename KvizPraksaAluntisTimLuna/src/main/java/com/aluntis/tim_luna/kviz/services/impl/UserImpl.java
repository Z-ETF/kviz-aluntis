package com.aluntis.tim_luna.kviz.services.impl;

import com.aluntis.tim_luna.kviz.base.CrudJpaService;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.User;
import com.aluntis.tim_luna.kviz.models.entities.UserEntity;
import com.aluntis.tim_luna.kviz.repositories.UserEntityRepository;
import com.aluntis.tim_luna.kviz.services.UserService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class UserImpl extends CrudJpaService<UserEntity, Integer> implements UserService {
    
    private final ModelMapper modelMapper;
    private final UserEntityRepository repository;
    
    public UserImpl(UserEntityRepository userEntityRepository, ModelMapper modelMapper, ModelMapper modelMapper1, UserEntityRepository repository){
        super(userEntityRepository, UserEntity.class, modelMapper);
        this.modelMapper = modelMapper1;
        this.repository = repository;
    }
    
}
