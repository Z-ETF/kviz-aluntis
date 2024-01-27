package com.aluntis.tim_luna.kviz.repositories;

import com.aluntis.tim_luna.kviz.models.entities.SingleChoicePitanjeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SingleChoicePitanjeEntityRepository extends JpaRepository<SingleChoicePitanjeEntity, Integer> {
    
    List<SingleChoicePitanjeEntity> getAllByOblast_Id(Integer id);
    
    // Fetch 'tacan_odgovor'
    @Query("SELECT q.tacanOdgovor FROM SingleChoicePitanjeEntity q WHERE q.id = :questionId")
    Integer findTacanOdgovorById(Integer questionId);
    
    // Fetch svih raspoloživih Id iz tabele
    @Query("SELECT q.id FROM SingleChoicePitanjeEntity q")
    List<Integer> findAllQuestionsIds();
}
