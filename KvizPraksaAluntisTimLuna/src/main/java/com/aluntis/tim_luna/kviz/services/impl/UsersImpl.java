package com.aluntis.tim_luna.kviz.services.impl;

import com.aluntis.tim_luna.kviz.base.CrudJpaService;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.entities.UsersEntity;
import com.aluntis.tim_luna.kviz.models.questions.UsersInformation;
import com.aluntis.tim_luna.kviz.models.questions.UsersScore;
import com.aluntis.tim_luna.kviz.repositories.UsersEntityRepository;
import com.aluntis.tim_luna.kviz.services.UsersService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class UsersImpl extends CrudJpaService<UsersEntity, Integer> implements UsersService {
    
    public final UsersEntityRepository usersEntityRepository;
    private final ModelMapper modelMapper;
    
    public UsersImpl(UsersEntityRepository usersEntityRepository, ModelMapper modelMapper){
        super(usersEntityRepository, UsersEntity.class, modelMapper);
        this.usersEntityRepository = usersEntityRepository;
        this.modelMapper = modelMapper;
    }
    
    @Override
    public void incrementScore(String username) {
        UsersEntity usersEntity = usersEntityRepository.findByUsername(username);
        if (usersEntity != null) {
            usersEntity.setScore(usersEntity.getScore() + 1);
            usersEntityRepository.save(usersEntity);
        }
    }
    
    @Override
    public Integer getUserScore(String username) {
        UsersEntity usersEntity = usersEntityRepository.findByUsername(username);
        return usersEntity != null ? usersEntity.getScore() : 0;
    }
    
    @Override
    public UsersInformation resetUserScore(UsersScore usersScore) {
        UsersEntity usersEntity = usersEntityRepository.findByUsername(usersScore.getUsername());
        if (usersEntity != null) {
            usersEntity.setScore(usersScore.getScore());
            usersEntityRepository.save(usersEntity);
            
            return modelMapper.map(usersEntity, UsersInformation.class);
        } else {
            throw new NotFoundException("User not found");
        }
    }
    
    
}
