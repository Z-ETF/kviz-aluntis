package com.aluntis.tim_luna.kviz.repositories;

import com.aluntis.tim_luna.kviz.models.entities.SpajalicaPitanjeEntity;
import com.aluntis.tim_luna.kviz.models.entities.TrueFalsePitanjeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SpajalicaPitanjeEntityRepository extends JpaRepository<SpajalicaPitanjeEntity, Integer> {
    
    List<SpajalicaPitanjeEntity> getAllByOblast_Id(Integer id);
    
    // Fetch svih raspoloživih Id iz tabele
    @Query("SELECT q.id FROM SpajalicaPitanjeEntity q")
    List<Integer> findAllQuestionsIds();
}
