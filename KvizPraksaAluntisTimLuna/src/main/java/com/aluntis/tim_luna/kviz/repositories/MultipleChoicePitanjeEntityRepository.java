package com.aluntis.tim_luna.kviz.repositories;

import com.aluntis.tim_luna.kviz.models.entities.MultipleChoicePitanjeEntity;
import org.springframework.data.jpa.repository.Query;

public interface MultipleChoicePitanjeEntityRepository extends QuestionRepository<MultipleChoicePitanjeEntity, Integer> {
    
    // Fetch 'tacan_odgovor'
    @Query("SELECT q.tacanOdgovor FROM MultipleChoicePitanjeEntity q WHERE q.id = :questionId")
    String findTacanOdgovorById(Integer questionId);
    
}
