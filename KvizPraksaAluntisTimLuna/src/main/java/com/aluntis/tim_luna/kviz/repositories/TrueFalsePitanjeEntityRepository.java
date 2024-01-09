package com.aluntis.tim_luna.kviz.repositories;

import com.aluntis.tim_luna.kviz.models.entities.TrueFalsePitanjeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrueFalsePitanjeEntityRepository extends JpaRepository<TrueFalsePitanjeEntity, Integer> {
    
    List<TrueFalsePitanjeEntity> getAllByOblast_Id(Integer id);
}
