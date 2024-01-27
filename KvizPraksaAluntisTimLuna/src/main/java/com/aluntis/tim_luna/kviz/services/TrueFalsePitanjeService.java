package com.aluntis.tim_luna.kviz.services;

import com.aluntis.tim_luna.kviz.base.CrudService;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.TrueFalsePitanje;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.TrueFalsePitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.TrueFalsePitanjeQuestion;

import java.util.List;

public interface TrueFalsePitanjeService extends CrudService<Integer> {
    
    List<TrueFalsePitanje> getAllTrueFalsePitanjeByOblastId(Integer id);
    
    TrueFalsePitanjeQuestion getRandomQuestion() throws NotFoundException;
    Boolean isCorrectAnswer(Integer questionId, TrueFalsePitanjeAnswer answer) throws NotFoundException;
    AnswerResponse checkAnswer(TrueFalsePitanjeAnswer answer);
    
}
