package com.aluntis.tim_luna.kviz.services.impl.questionimpl;

import com.aluntis.tim_luna.kviz.base.QuestionServiceImpl;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.entities.SingleChoicePitanjeEntity;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.SingleChoicePitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.SingleChoicePitanjeQuestion;
import com.aluntis.tim_luna.kviz.repositories.SingleChoicePitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.UsersService;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class SingleChoiceQuestionServiceImpl extends QuestionServiceImpl<SingleChoicePitanjeAnswer, SingleChoicePitanjeEntity, SingleChoicePitanjeQuestion, Integer> {
    
    private final SingleChoicePitanjeEntityRepository singleChoicePitanjeEntityRepository;
    private final UsersService usersService;
    
    public SingleChoiceQuestionServiceImpl(SingleChoicePitanjeEntityRepository singleChoicePitanjeEntityRepository, ModelMapper modelMapper, UsersService usersService){
        super(singleChoicePitanjeEntityRepository, modelMapper, SingleChoicePitanjeQuestion.class, usersService);
        this.singleChoicePitanjeEntityRepository = singleChoicePitanjeEntityRepository;
        this.usersService = usersService;
    }
    
    @Override
    public Boolean isCorrectAnswer(Integer questionId, SingleChoicePitanjeAnswer userAnswer) {
        Integer correctAnswer = singleChoicePitanjeEntityRepository.findTacanOdgovorById(questionId);
        if (correctAnswer == null) {
            throw new NotFoundException("No questions available");
        }
        return correctAnswer.equals(userAnswer.getOdgovorIgraca());
    }
    
    @Override
    public Integer findTacanOdgovorById(Integer questionId){
        return singleChoicePitanjeEntityRepository.findTacanOdgovorById(questionId);
    }
    
}
