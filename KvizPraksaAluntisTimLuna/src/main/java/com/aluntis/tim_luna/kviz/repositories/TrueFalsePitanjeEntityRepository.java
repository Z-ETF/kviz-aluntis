package com.aluntis.tim_luna.kviz.repositories;

import com.aluntis.tim_luna.kviz.models.entities.TrueFalsePitanjeEntity;
import org.springframework.data.jpa.repository.Query;

public interface TrueFalsePitanjeEntityRepository extends QuestionRepository<TrueFalsePitanjeEntity, Integer> {
    
    // Fetch 'tacan_odgovor'
    @Query("SELECT q.tacanOdgovor FROM TrueFalsePitanjeEntity q WHERE q.id = :questionId")
    Byte findTacanOdgovorById(Integer questionId);
    
    
    
}
