package com.aluntis.tim_luna.kviz.repositories;

import com.aluntis.tim_luna.kviz.base.IOblastEntity;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;

@NoRepositoryBean
public interface QuestionRepository<T extends IOblastEntity, ID> extends GenericRepository<T, ID>{
    
    
    <T> List<T> findAllPitanjaByOblastId(ID id);
}
