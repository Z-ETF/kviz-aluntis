package com.aluntis.tim_luna.kviz.services;

import com.aluntis.tim_luna.kviz.base.CrudService;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.SingleChoicePitanje;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.SingleChoicePitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.SingleChoicePitanjeQuestion;

import java.util.List;

public interface SingleChoicePitanjeService extends CrudService<Integer> {
    
    List<SingleChoicePitanje> getAllSingleChoicePitanjeByOblastId(Integer id);
    
    SingleChoicePitanjeQuestion getRandomQuestion() throws NotFoundException;
    Boolean isCorrectAnswer(Integer questionId, SingleChoicePitanjeAnswer answer);
    AnswerResponse checkAnswer(SingleChoicePitanjeAnswer answer);
    
}
