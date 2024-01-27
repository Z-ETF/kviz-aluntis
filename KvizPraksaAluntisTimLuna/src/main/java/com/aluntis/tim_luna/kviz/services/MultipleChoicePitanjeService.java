package com.aluntis.tim_luna.kviz.services;

import com.aluntis.tim_luna.kviz.base.CrudService;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.MultipleChoicePitanje;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.MultipleChoicePitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.MultipleChoicePitanjeQuestion;

import java.util.List;

public interface MultipleChoicePitanjeService extends CrudService<Integer> {
    
    List<MultipleChoicePitanje> getAllMultipleChoicePitanjeByOblastId(Integer id);
    
    MultipleChoicePitanjeQuestion getRandomQuestion() throws NotFoundException;
    Boolean isCorrectAnswer(Integer questionId, MultipleChoicePitanjeAnswer answer);
    AnswerResponse checkAnswer(MultipleChoicePitanjeAnswer answer);
}
