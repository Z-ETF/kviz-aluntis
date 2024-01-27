package com.aluntis.tim_luna.kviz.services.impl;

import com.aluntis.tim_luna.kviz.base.CrudJpaService;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.MultipleChoicePitanje;
import com.aluntis.tim_luna.kviz.models.entities.MultipleChoicePitanjeEntity;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.MultipleChoicePitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.MultipleChoicePitanjeQuestion;
import com.aluntis.tim_luna.kviz.repositories.MultipleChoicePitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.MultipleChoicePitanjeService;
import com.aluntis.tim_luna.kviz.services.UsersService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.*;
import java.util.stream.Collectors;


@Service
@Transactional
public class MultipleChoicePitanjeImpl extends CrudJpaService<MultipleChoicePitanjeEntity, Integer> implements MultipleChoicePitanjeService {
    
    private final Queue<Integer> shuffledQuestions = new LinkedList<>();
    
    private final ModelMapper modelMapper;
    private final MultipleChoicePitanjeEntityRepository multipleChoicePitanjeEntityRepository;
    
    private final UsersService usersService;
    
    public MultipleChoicePitanjeImpl(MultipleChoicePitanjeEntityRepository multipleChoicePitanjeEntityRepository, ModelMapper modelMapper, UsersService usersService) {
        super(multipleChoicePitanjeEntityRepository, MultipleChoicePitanjeEntity.class, modelMapper);
        this.modelMapper = modelMapper;
        this.multipleChoicePitanjeEntityRepository = multipleChoicePitanjeEntityRepository;
        this.usersService = usersService;
    }
    
    @Override
    public List<MultipleChoicePitanje> getAllMultipleChoicePitanjeByOblastId(Integer id) {
        return multipleChoicePitanjeEntityRepository.getAllByOblast_Id(id)
                .stream()
                .map(multipleChoicePitanjeEntity -> modelMapper.map(multipleChoicePitanjeEntity, MultipleChoicePitanje.class))
                .collect(Collectors.toList());
    }
    
    @Override
    public MultipleChoicePitanjeQuestion getRandomQuestion() throws NotFoundException {

        if (shuffledQuestions.isEmpty()) {
            List<Integer> questionIds = multipleChoicePitanjeEntityRepository.findAllQuestionsIds();
            if (questionIds.isEmpty()) {
                throw new NotFoundException("No questions available");
                
            }
            Collections.shuffle(questionIds); //Svaki ID ce biti na random poziciji ...
            shuffledQuestions.addAll(questionIds);
        }
        
        Integer questionId = shuffledQuestions.poll();
        
        return multipleChoicePitanjeEntityRepository.findById(questionId)
                .map(entity -> modelMapper.map(entity, MultipleChoicePitanjeQuestion.class))
                .orElseThrow(() -> new NotFoundException("No questions available"));
        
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
    public AnswerResponse checkAnswer(@RequestBody MultipleChoicePitanjeAnswer userAnswer) {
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