package com.aluntis.tim_luna.kviz.services.impl.questionimpl;

import com.aluntis.tim_luna.kviz.base.QuestionServiceImpl;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.entities.TrueFalsePitanjeEntity;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.TrueFalsePitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.TrueFalsePitanjeQuestion;
import com.aluntis.tim_luna.kviz.repositories.TrueFalsePitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.UsersService;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class TrueFalseQuestionServiceImpl extends QuestionServiceImpl<TrueFalsePitanjeAnswer, TrueFalsePitanjeEntity, TrueFalsePitanjeQuestion> {
    
    private final TrueFalsePitanjeEntityRepository trueFalsePitanjeEntityRepository;
    private final UsersService usersService;
    
    
    public TrueFalseQuestionServiceImpl(TrueFalsePitanjeEntityRepository trueFalsePitanjeEntityRepository, ModelMapper modelMapper, UsersService usersService){
        super(trueFalsePitanjeEntityRepository, modelMapper, TrueFalsePitanjeQuestion.class, usersService);
        this.trueFalsePitanjeEntityRepository = trueFalsePitanjeEntityRepository;
        this.usersService = usersService;
    }
    
    @Override
    public Boolean isCorrectAnswer(Integer questionId, TrueFalsePitanjeAnswer userAnswer) throws NotFoundException {
        Byte correctAnswer = trueFalsePitanjeEntityRepository.findTacanOdgovorById(questionId);
        if (correctAnswer == null) {
            throw new NotFoundException("Question with ID " + questionId + " not found");
        }
        return correctAnswer == userAnswer.getTacanOdgovor();
    }
    
    @Override
    public AnswerResponse checkAnswer(@RequestBody TrueFalsePitanjeAnswer userAnswer) {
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
