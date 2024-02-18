package com.aluntis.tim_luna.kviz.repositories;

import com.aluntis.tim_luna.kviz.base.BaseOblastEntity;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;

@NoRepositoryBean
public interface QuestionRepository<T extends BaseOblastEntity, ID> extends GenericRepository<T, ID>{
    
    List<T> findAllPitanjaByOblastId(ID id);
}
