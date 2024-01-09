package com.aluntis.tim_luna.kviz.services.impl;

import com.aluntis.tim_luna.kviz.base.CrudJpaService;
import com.aluntis.tim_luna.kviz.models.entities.UserEntity;
import com.aluntis.tim_luna.kviz.repositories.UserEntityRepository;
import com.aluntis.tim_luna.kviz.services.UserService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class UserImpl extends CrudJpaService<UserEntity, Integer> implements UserService {
    
    public UserImpl(UserEntityRepository userEntityRepository, ModelMapper modelMapper){
        super(userEntityRepository, UserEntity.class, modelMapper);
    }
    
}
