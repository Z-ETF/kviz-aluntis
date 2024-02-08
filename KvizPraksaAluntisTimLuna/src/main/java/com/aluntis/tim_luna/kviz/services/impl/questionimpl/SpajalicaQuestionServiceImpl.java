package com.aluntis.tim_luna.kviz.services.impl.questionimpl;

import com.aluntis.tim_luna.kviz.base.QuestionServiceImpl;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.entities.SpajalicaPitanjeEntity;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.SpajalicaPairs;
import com.aluntis.tim_luna.kviz.models.questions.SpajalicaPitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.SpajalicaPitanjeQuestion;
import com.aluntis.tim_luna.kviz.repositories.SpajalicaPitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.UsersService;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class SpajalicaQuestionServiceImpl extends QuestionServiceImpl<SpajalicaPitanjeAnswer, SpajalicaPitanjeEntity, SpajalicaPitanjeQuestion> {
    
    private final SpajalicaPitanjeEntityRepository spajalicaPitanjeEntityRepository;
    private final UsersService usersService;
    
    public SpajalicaQuestionServiceImpl(SpajalicaPitanjeEntityRepository spajalicaPitanjeEntityRepository, ModelMapper modelMapper, UsersService usersService) {
        super(spajalicaPitanjeEntityRepository, modelMapper, SpajalicaPitanjeQuestion.class, usersService);
        this.spajalicaPitanjeEntityRepository = spajalicaPitanjeEntityRepository;
        this.usersService = usersService;
    }
    
    @Override
    public SpajalicaPitanjeQuestion getRandomQuestion() throws NotFoundException {
        List<Integer> questionIds = spajalicaPitanjeEntityRepository.findAllQuestionsIds();
        if (questionIds.isEmpty()) {
            throw new NotFoundException("No questions available");
        }
        // Shuffle the list of IDs and pick the first one
        Collections.shuffle(questionIds);
        Integer randomQuestionId = questionIds.get(0);
        
        // Fetch the random question entity using the selected ID
        SpajalicaPitanjeEntity questionEntity = spajalicaPitanjeEntityRepository.findById(randomQuestionId)
                .orElseThrow(() -> new NotFoundException("Question not found with ID: " + randomQuestionId));
        
        // Prepare and return the question for the player
        return prepareQuestionForPlayer(questionEntity);
    }
    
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
