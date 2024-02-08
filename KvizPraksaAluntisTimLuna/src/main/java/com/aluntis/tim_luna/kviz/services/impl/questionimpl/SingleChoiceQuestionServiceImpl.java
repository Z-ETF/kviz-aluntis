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
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class SingleChoiceQuestionServiceImpl extends QuestionServiceImpl<SingleChoicePitanjeAnswer, SingleChoicePitanjeEntity, SingleChoicePitanjeQuestion> {
    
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
        return correctAnswer.equals(userAnswer.getTacanOdgovor());
    }
    
    @Override
    public AnswerResponse checkAnswer(@RequestBody SingleChoicePitanjeAnswer userAnswer) {
        boolean isCorrect = isCorrectAnswer(userAnswer.getId(), userAnswer);
        
        AnswerResponse response = new AnswerResponse();
        response.setIsCorrect(isCorrect);
        
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        if (isCorrect) {
            usersService.incrementScore(username);
        }
        
        response.setScore(usersService.getUserScore(username));
        
        return response;
    }
    
}
