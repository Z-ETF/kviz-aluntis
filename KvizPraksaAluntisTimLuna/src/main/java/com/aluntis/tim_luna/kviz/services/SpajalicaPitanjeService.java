package com.aluntis.tim_luna.kviz.services;

import com.aluntis.tim_luna.kviz.base.CrudService;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.SpajalicaPitanje;
import com.aluntis.tim_luna.kviz.models.entities.SpajalicaPitanjeEntity;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.SpajalicaPitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.SpajalicaPitanjeQuestion;

import java.util.List;

public interface SpajalicaPitanjeService extends CrudService<Integer> {
    
    List<SpajalicaPitanje> getAllSpajalicaPitanjeByOblastId(Integer id);
    
    SpajalicaPitanjeQuestion getRandomQuestion() throws NotFoundException;
    SpajalicaPitanjeQuestion prepareQuestionForPlayer(SpajalicaPitanjeEntity questionEntity);
    
    Boolean isCorrectAnswer(Integer questionId, SpajalicaPitanjeAnswer answer);
    Boolean checkPair(SpajalicaPitanjeEntity questionEntity, String spojkaLijeva, String spojkaDesna);
    AnswerResponse checkAnswer(SpajalicaPitanjeAnswer answer);
    
    
}
