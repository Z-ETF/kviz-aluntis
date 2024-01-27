package com.aluntis.tim_luna.kviz.services.impl;

import com.aluntis.tim_luna.kviz.base.CrudJpaService;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.SpajalicaPairs;
import com.aluntis.tim_luna.kviz.models.SpajalicaPitanje;
import com.aluntis.tim_luna.kviz.models.entities.SpajalicaPitanjeEntity;
import com.aluntis.tim_luna.kviz.models.questions.SpajalicaPitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.SpajalicaPitanjeQuestion;
import com.aluntis.tim_luna.kviz.repositories.SpajalicaPitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.SpajalicaPitanjeService;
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
public class SpajalicaPitanjeImpl extends CrudJpaService<SpajalicaPitanjeEntity, Integer> implements SpajalicaPitanjeService {
    
    private final Queue<Integer> shuffledQuestions = new LinkedList<>();
    
    private final SpajalicaPitanjeEntityRepository spajalicaPitanjeEntityRepository;
    private final ModelMapper modelMapper;
    
    private final UsersService usersService;
    
    public SpajalicaPitanjeImpl(SpajalicaPitanjeEntityRepository spajalicaPitanjeEntityRepository, ModelMapper modelMapper, UsersService usersService){
        super(spajalicaPitanjeEntityRepository, SpajalicaPitanjeEntity.class, modelMapper);
        this.modelMapper = modelMapper;
        this.spajalicaPitanjeEntityRepository = spajalicaPitanjeEntityRepository;
        this.usersService = usersService;
    }
    
    @Override
    public List<SpajalicaPitanje> getAllSpajalicaPitanjeByOblastId(Integer id) {
        return spajalicaPitanjeEntityRepository.getAllByOblast_Id(id)
                .stream()
                .map(spajalicaPitanjeEntity -> modelMapper.map(spajalicaPitanjeEntity, SpajalicaPitanje.class))
                .collect(Collectors.toList());
    }
    
    @Override
    public SpajalicaPitanjeQuestion getRandomQuestion() throws NotFoundException {
        if (shuffledQuestions.isEmpty()) {
            List<Integer> questionIds = spajalicaPitanjeEntityRepository.findAllQuestionsIds();
            if (questionIds.isEmpty()) {
                throw new NotFoundException("No questions available");
            }
            Collections.shuffle(questionIds);
            shuffledQuestions.addAll(questionIds);
        }
        
        Integer questionId = shuffledQuestions.poll();
        
        SpajalicaPitanjeEntity questionEntity = spajalicaPitanjeEntityRepository.findById(questionId)
                .orElseThrow(() -> new NotFoundException("No questions available"));
        
        return prepareQuestionForPlayer(questionEntity);
    }
    
    @Override
    public SpajalicaPitanjeQuestion prepareQuestionForPlayer(SpajalicaPitanjeEntity questionEntity) {
        List<String> leftMatches = new ArrayList<>();
        leftMatches.add(questionEntity.getSpojkaLijeva1());
        leftMatches.add(questionEntity.getSpojkaLijeva2());
        leftMatches.add(questionEntity.getSpojkaLijeva3());
        leftMatches.add(questionEntity.getSpojkaLijeva4());
        leftMatches.add(questionEntity.getSpojkaLijeva5());
        
        List<String> rightMatches = new ArrayList<>();
        rightMatches.add(questionEntity.getSpojkaDesna1());
        rightMatches.add(questionEntity.getSpojkaDesna2());
        rightMatches.add(questionEntity.getSpojkaDesna3());
        rightMatches.add(questionEntity.getSpojkaDesna4());
        rightMatches.add(questionEntity.getSpojkaDesna5());
        
        Collections.shuffle(leftMatches);
        Collections.shuffle(rightMatches);
        
        return new SpajalicaPitanjeQuestion(questionEntity.getId(), questionEntity.getTekstPitanja(), leftMatches, rightMatches);
    }
    
    @Override
    public Boolean isCorrectAnswer(Integer questionId, SpajalicaPitanjeAnswer answer) {
        SpajalicaPitanjeEntity questionEntity = spajalicaPitanjeEntityRepository.findById(questionId)
                .orElseThrow(() -> new NotFoundException("No questions available"));
        
        return checkPair(questionEntity, answer.getSpojkaLijeva(), answer.getSpojkaDesna());
    }
    
    @Override
    public Boolean checkPair(SpajalicaPitanjeEntity questionEntity, String spojkaLijeva, String spojkaDesna) {
        
        System.out.println("Checking Pair: " + spojkaLijeva + " - " + spojkaDesna);
        
        List<SpajalicaPairs> pairs = Arrays.asList(
                new SpajalicaPairs(questionEntity.getSpojkaLijeva1(), questionEntity.getSpojkaDesna1()),
                new SpajalicaPairs(questionEntity.getSpojkaLijeva2(), questionEntity.getSpojkaDesna2()),
                new SpajalicaPairs(questionEntity.getSpojkaLijeva3(), questionEntity.getSpojkaDesna3()),
                new SpajalicaPairs(questionEntity.getSpojkaLijeva4(), questionEntity.getSpojkaDesna4()),
                new SpajalicaPairs(questionEntity.getSpojkaLijeva5(), questionEntity.getSpojkaDesna5())
        );
        
        return pairs.stream()
                .anyMatch(pair -> spojkaLijeva.equals(pair.getLeft()) && spojkaDesna.equals(pair.getRight()));
    }
    
    @Override
    public AnswerResponse checkAnswer(@RequestBody SpajalicaPitanjeAnswer userAnswer) {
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
