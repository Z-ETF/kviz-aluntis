package com.aluntis.tim_luna.kviz.base;

import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;

import java.util.List;

public interface QuestionService <ANSW, ENTY, QUES>{
    
    QUES getRandomQuestion() throws NotFoundException;
    AnswerResponse checkAnswer(ANSW answer);
    
    QUES getRandomQuestionByOblastName(String oblastName) throws NotFoundException;
    Boolean isCorrectAnswer(Integer questionId, ANSW answer);
    
}

//T - AnswerModel
//U - QuestionEntityModel
//V - QuestionDTO

