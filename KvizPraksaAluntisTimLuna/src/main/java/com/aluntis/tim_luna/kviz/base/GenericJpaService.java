package com.aluntis.tim_luna.kviz.base;

import com.aluntis.tim_luna.kviz.repositories.QuestionRepository;
import jakarta.transaction.Transactional;
import lombok.Getter;
import org.modelmapper.ModelMapper;
import org.springframework.data.jpa.repository.JpaRepository;

import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;

@Transactional
@Getter
public class GenericJpaService <E extends BaseEntity<ID> & IOblastEntity, ID extends Serializable> extends CrudJpaService<E, ID> implements GenericService<ID>{
    
    private final QuestionRepository<E, ID> questionRepository;
    private final ModelMapper modelMapper;
    
    public GenericJpaService(QuestionRepository<E, ID> questionRepository, Class<E> entityClass, ModelMapper modelMapper) {
        super(questionRepository, entityClass, modelMapper);
        this.questionRepository = questionRepository;
        this.modelMapper = modelMapper;
    }
    
    @Override
    public <T> List<T> findAllPitanjaByOblastId(ID id, Class<T> resultDtoClass) {
        return questionRepository.findAllPitanjaByOblastId(id)
                .stream()
                .map(entity -> modelMapper.map(entity, resultDtoClass))
                .collect(Collectors.toList());
    }
}
