package com.aluntis.tim_luna.kviz.repositories;

import com.aluntis.tim_luna.kviz.base.BaseOblastEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;

@NoRepositoryBean
public interface GenericRepository<T extends BaseOblastEntity, ID> extends JpaRepository<T, ID> {
    
    @Query("SELECT q.id FROM #{#entityName} q WHERE q.oblast.naziv = :oblastName")
    List<ID> findAllQuestionIdsByOblastName(String oblastName);
    
    @Query("SELECT q.id FROM #{#entityName} q")
    List<Integer> findAllQuestionsIds();
    
}
