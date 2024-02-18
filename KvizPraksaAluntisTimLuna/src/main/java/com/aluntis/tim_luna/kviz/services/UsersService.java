package com.aluntis.tim_luna.kviz.services;

import com.aluntis.tim_luna.kviz.base.CrudService;
import com.aluntis.tim_luna.kviz.models.questions.UsersInformation;
import com.aluntis.tim_luna.kviz.models.questions.UsersScore;

public interface UsersService extends CrudService<Integer>{
    
    void incrementScore(String username);
    Integer getUserScore(String username);
    UsersInformation resetUserScore(UsersScore usersScore);
    
    // In UsersService.java
    boolean validateCredentials(String username, String password);
    
}
