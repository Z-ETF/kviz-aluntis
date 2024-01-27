package com.aluntis.tim_luna.kviz.repositories;

import com.aluntis.tim_luna.kviz.models.entities.TrueFalsePitanjeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TrueFalsePitanjeEntityRepository extends JpaRepository<TrueFalsePitanjeEntity, Integer> {
    
    List<TrueFalsePitanjeEntity> getAllByOblast_Id(Integer id);
    
    // Fetch 'tacan_odgovor'
    @Query("SELECT q.tacanOdgovor FROM TrueFalsePitanjeEntity q WHERE q.id = :questionId")
    Byte findTacanOdgovorById(Integer questionId);
    
    // Fetch svih raspoloživih Id iz tabele
    @Query("SELECT q.id FROM TrueFalsePitanjeEntity q")
    List<Integer> findAllQuestionsIds();

}
