package com.aluntis.tim_luna.kviz.repositories;

import com.aluntis.tim_luna.kviz.models.entities.MultipleChoicePitanjeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MultipleChoicePitanjeEntityRepository extends JpaRepository<MultipleChoicePitanjeEntity, Integer> {
    
    List<MultipleChoicePitanjeEntity> getAllByOblast_Id(Integer id);
    
    // Fetch 'tacan_odgovor'
    @Query("SELECT q.tacanOdgovor FROM MultipleChoicePitanjeEntity q WHERE q.id = :questionId")
    String findTacanOdgovorById(Integer questionId);
    
    // Fetch svih raspoloživih Id iz tabele
    @Query("SELECT q.id FROM MultipleChoicePitanjeEntity q")
    List<Integer> findAllQuestionsIds();
}
