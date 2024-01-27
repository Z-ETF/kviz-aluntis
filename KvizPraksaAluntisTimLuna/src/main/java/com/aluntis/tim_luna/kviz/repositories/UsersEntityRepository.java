package com.aluntis.tim_luna.kviz.repositories;

import com.aluntis.tim_luna.kviz.models.entities.UsersEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersEntityRepository extends JpaRepository<UsersEntity, Integer> {
    
    UsersEntity findByUsername(String username);

}
