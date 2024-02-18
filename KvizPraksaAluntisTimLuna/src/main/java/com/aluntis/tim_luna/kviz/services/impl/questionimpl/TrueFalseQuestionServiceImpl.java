package com.aluntis.tim_luna.kviz.services.impl.questionimpl;

import com.aluntis.tim_luna.kviz.base.QuestionServiceImpl;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.entities.TrueFalsePitanjeEntity;
import com.aluntis.tim_luna.kviz.models.questions.TrueFalsePitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.TrueFalsePitanjeQuestion;
import com.aluntis.tim_luna.kviz.repositories.TrueFalsePitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.UsersService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class TrueFalseQuestionServiceImpl extends QuestionServiceImpl<TrueFalsePitanjeAnswer, TrueFalsePitanjeEntity, TrueFalsePitanjeQuestion, Byte> {
    
    private final TrueFalsePitanjeEntityRepository trueFalsePitanjeEntityRepository;
    
    public TrueFalseQuestionServiceImpl(TrueFalsePitanjeEntityRepository trueFalsePitanjeEntityRepository, ModelMapper modelMapper, UsersService usersService){
        super(trueFalsePitanjeEntityRepository, modelMapper, TrueFalsePitanjeQuestion.class, usersService);
        this.trueFalsePitanjeEntityRepository = trueFalsePitanjeEntityRepository;
    }
    
    @Override
    public Boolean isCorrectAnswer(Integer questionId, TrueFalsePitanjeAnswer userAnswer) throws NotFoundException {
        Byte correctAnswer = trueFalsePitanjeEntityRepository.findTacanOdgovorById(questionId);
        if (correctAnswer == null) {
            throw new NotFoundException("Question with ID " + questionId + " not found");
        }
        return correctAnswer.equals(userAnswer.getOdgovorIgraca());
    }
    
    @Override
    public Byte findTacanOdgovorById(Integer questionId) {
        return trueFalsePitanjeEntityRepository.findTacanOdgovorById(questionId);
    }
    
    
}
