package com.aluntis.tim_luna.kviz.services.impl.questionimpl;

import com.aluntis.tim_luna.kviz.base.QuestionServiceImpl;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.entities.MultipleChoicePitanjeEntity;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.MultipleChoicePitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.MultipleChoicePitanjeQuestion;
import com.aluntis.tim_luna.kviz.repositories.MultipleChoicePitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.UsersService;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class MultipleChoiceQuestionServiceImpl extends QuestionServiceImpl<MultipleChoicePitanjeAnswer, MultipleChoicePitanjeEntity, MultipleChoicePitanjeQuestion> {
    
    private final MultipleChoicePitanjeEntityRepository multipleChoicePitanjeEntityRepository;
    private final UsersService usersService;
    
    
    public MultipleChoiceQuestionServiceImpl(MultipleChoicePitanjeEntityRepository multipleChoicePitanjeEntityRepository, ModelMapper modelMapper, UsersService usersService){
        super(multipleChoicePitanjeEntityRepository, modelMapper, MultipleChoicePitanjeQuestion.class, usersService);
        this.multipleChoicePitanjeEntityRepository = multipleChoicePitanjeEntityRepository;
        this.usersService = usersService;
    }
    
    @Override
    public Boolean isCorrectAnswer(Integer questionId, MultipleChoicePitanjeAnswer userAnswer) {
        String correctAnswer = multipleChoicePitanjeEntityRepository.findTacanOdgovorById(questionId);
        if (correctAnswer == null) {
            throw new NotFoundException("Question with ID " + questionId + " not found");
        }
        
        Set<String> correctAnswerSet = Arrays.stream(correctAnswer.split(",")).collect(Collectors.toSet());
        
        Set<String> userAnswerSet = Arrays.stream(userAnswer.getTacanOdgovor().split(",")).collect(Collectors.toSet());
        
        return correctAnswerSet.equals(userAnswerSet);
    }
    
    @Override
    public AnswerResponse checkAnswer(MultipleChoicePitanjeAnswer userAnswer){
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
