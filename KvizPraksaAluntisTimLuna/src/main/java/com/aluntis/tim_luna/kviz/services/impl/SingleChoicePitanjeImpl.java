package com.aluntis.tim_luna.kviz.services.impl;

import com.aluntis.tim_luna.kviz.base.CrudJpaService;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.SingleChoicePitanje;
import com.aluntis.tim_luna.kviz.models.entities.SingleChoicePitanjeEntity;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.SingleChoicePitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.SingleChoicePitanjeQuestion;
import com.aluntis.tim_luna.kviz.repositories.SingleChoicePitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.SingleChoicePitanjeService;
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
public class SingleChoicePitanjeImpl extends CrudJpaService<SingleChoicePitanjeEntity, Integer> implements SingleChoicePitanjeService {
    
    private final Queue<Integer> shuffledQuestions = new LinkedList<>();
    
    private final ModelMapper modelMapper;
    private final SingleChoicePitanjeEntityRepository singleChoicePitanjeEntityRepository;
    
    private final UsersService usersService;
    
    public SingleChoicePitanjeImpl(SingleChoicePitanjeEntityRepository singleChoicePitanjeEntityRepository, ModelMapper modelMapper, UsersService usersService){
        super(singleChoicePitanjeEntityRepository, SingleChoicePitanjeEntity.class, modelMapper);
        this.modelMapper = modelMapper;
        this.singleChoicePitanjeEntityRepository = singleChoicePitanjeEntityRepository;
        this.usersService = usersService;
    }
    
    @Override
    public List<SingleChoicePitanje> getAllSingleChoicePitanjeByOblastId(Integer id) {
        return singleChoicePitanjeEntityRepository.getAllByOblast_Id(id)
                .stream()
                .map(singleChoicePitanjeEntity -> modelMapper.map(singleChoicePitanjeEntity, SingleChoicePitanje.class))
                .collect(Collectors.toList());
    }
    
    @Override
    public SingleChoicePitanjeQuestion getRandomQuestion() throws NotFoundException {

        if (shuffledQuestions.isEmpty()) {
            List<Integer> questionIds = singleChoicePitanjeEntityRepository.findAllQuestionsIds();
            if (questionIds.isEmpty()) {
                throw new NotFoundException("No questions available");
            }
            Collections.shuffle(questionIds); //Svaki ID ce biti na random poziciji ...
            shuffledQuestions.addAll(questionIds);
        }
        
        Integer questionId = shuffledQuestions.poll();
        
        return singleChoicePitanjeEntityRepository.findById(questionId)
                .map(entity -> modelMapper.map(entity, SingleChoicePitanjeQuestion.class))
                .orElseThrow(() -> new NotFoundException("No questions available"));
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
