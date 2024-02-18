package com.aluntis.tim_luna.kviz.services.impl.questionimpl;

import com.aluntis.tim_luna.kviz.base.QuestionServiceImpl;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.entities.MultipleChoicePitanjeEntity;
import com.aluntis.tim_luna.kviz.models.questions.MultipleChoicePitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.MultipleChoicePitanjeQuestion;
import com.aluntis.tim_luna.kviz.repositories.MultipleChoicePitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.UsersService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class MultipleChoiceQuestionServiceImpl extends QuestionServiceImpl<MultipleChoicePitanjeAnswer, MultipleChoicePitanjeEntity, MultipleChoicePitanjeQuestion, String> {
    
    private final MultipleChoicePitanjeEntityRepository multipleChoicePitanjeEntityRepository;
    
    public MultipleChoiceQuestionServiceImpl(MultipleChoicePitanjeEntityRepository multipleChoicePitanjeEntityRepository, ModelMapper modelMapper, UsersService usersService){
        super(multipleChoicePitanjeEntityRepository, modelMapper, MultipleChoicePitanjeQuestion.class, usersService);
        this.multipleChoicePitanjeEntityRepository = multipleChoicePitanjeEntityRepository;
    }
    
    @Override
    public Boolean isCorrectAnswer(Integer questionId, MultipleChoicePitanjeAnswer userAnswer) {
        String correctAnswer = multipleChoicePitanjeEntityRepository.findTacanOdgovorById(questionId);
        if (correctAnswer == null) {
            throw new NotFoundException("Question with ID " + questionId + " not found");
        }
        
        Set<String> correctAnswerSet = Arrays.stream(correctAnswer.split(",")).collect(Collectors.toSet());
        
        Set<String> userAnswerSet = Arrays.stream(userAnswer.getOdgovorIgraca().split(",")).collect(Collectors.toSet());
        
        return correctAnswerSet.equals(userAnswerSet);
    }
    
    @Override
    public String findTacanOdgovorById(Integer questionId) {
        return multipleChoicePitanjeEntityRepository.findTacanOdgovorById(questionId);
    }
    
}
