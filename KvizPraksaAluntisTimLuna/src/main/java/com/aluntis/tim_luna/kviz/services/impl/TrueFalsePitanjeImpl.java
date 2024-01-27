package com.aluntis.tim_luna.kviz.services.impl;

import com.aluntis.tim_luna.kviz.base.CrudJpaService;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.TrueFalsePitanje;
import com.aluntis.tim_luna.kviz.models.entities.TrueFalsePitanjeEntity;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.TrueFalsePitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.TrueFalsePitanjeQuestion;
import com.aluntis.tim_luna.kviz.repositories.TrueFalsePitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.TrueFalsePitanjeService;
import com.aluntis.tim_luna.kviz.services.UsersService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.stream.Collectors;

@Service
@Transactional
public class TrueFalsePitanjeImpl extends CrudJpaService<TrueFalsePitanjeEntity, Integer> implements TrueFalsePitanjeService {
    
    private final Queue<Integer> shuffledQuestions = new LinkedList<>();
    
    private final ModelMapper modelMapper;
    private final TrueFalsePitanjeEntityRepository trueFalsePitanjeEntityRepository;
    
    private final UsersService usersService;
    
    public TrueFalsePitanjeImpl(TrueFalsePitanjeEntityRepository trueFalsePitanjeEntityRepository, ModelMapper modelMapper, UsersService usersService){
        super(trueFalsePitanjeEntityRepository, TrueFalsePitanjeEntity.class, modelMapper);
        this.modelMapper = modelMapper;
        this.trueFalsePitanjeEntityRepository = trueFalsePitanjeEntityRepository;
        this.usersService = usersService;
    }
    
    @Override
    public List<TrueFalsePitanje> getAllTrueFalsePitanjeByOblastId(Integer id) {
        return trueFalsePitanjeEntityRepository.getAllByOblast_Id(id)
                .stream()
                .map(trueFalsePitanjeEntity -> modelMapper.map(trueFalsePitanjeEntity, TrueFalsePitanje.class))
                .collect(Collectors.toList());
    }
    
    @Override
    public TrueFalsePitanjeQuestion getRandomQuestion() throws NotFoundException {

        if (shuffledQuestions.isEmpty()) {
            List<Integer> questionIds = trueFalsePitanjeEntityRepository.findAllQuestionsIds();
            if (questionIds.isEmpty()) {
                throw new RuntimeException("No questions available");
            }
            Collections.shuffle(questionIds); //Svaki ID ce biti na random poziciji ...
            shuffledQuestions.addAll(questionIds);
        }
        
        Integer questionId = shuffledQuestions.poll();
        
        return trueFalsePitanjeEntityRepository.findById(questionId)
                .map(entity -> modelMapper.map(entity, TrueFalsePitanjeQuestion.class))
                .orElseThrow(() -> new NotFoundException("No questions available"));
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
