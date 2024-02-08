package com.aluntis.tim_luna.kviz.repositories;

import com.aluntis.tim_luna.kviz.models.entities.SingleChoicePitanjeEntity;
import org.springframework.data.jpa.repository.Query;

public interface SingleChoicePitanjeEntityRepository extends QuestionRepository<SingleChoicePitanjeEntity, Integer> {
    
    // Fetch 'tacan_odgovor'
    @Query("SELECT q.tacanOdgovor FROM SingleChoicePitanjeEntity q WHERE q.id = :questionId")
    Integer findTacanOdgovorById(Integer questionId);
    
}
