package com.aluntis.tim_luna.kviz.base;

import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.repositories.GenericRepository;
import com.aluntis.tim_luna.kviz.services.UsersService;
import org.modelmapper.ModelMapper;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.stream.Collectors;

public abstract class QuestionServiceImpl<ANSW extends Identifiable, ENTY extends Identifiable & IOblastEntity, QUES>  implements QuestionService<ANSW, ENTY, QUES> {
    
    private final ModelMapper modelMapper;
    private final Queue<Integer> shuffledQuestions = new LinkedList<>();
    private final Class<QUES> questionDtoClass;
    private final UsersService usersService;
    private final GenericRepository<ENTY, Integer> genericRepository;
    
    
    public QuestionServiceImpl(GenericRepository<ENTY, Integer> genericRepository, ModelMapper modelMapper, Class<QUES> questionDtoClass, UsersService usersService) {
        this.modelMapper = modelMapper;
        this.questionDtoClass = questionDtoClass;
        this.usersService = usersService;
        this.genericRepository = genericRepository;
    }
    
    @Override
    public QUES getRandomQuestion() throws NotFoundException {
        if (shuffledQuestions.isEmpty()) {
            List<Integer> questionIds = genericRepository.findAll().stream().map(ENTY::getId).collect(Collectors.toList());
            if (questionIds.isEmpty()) {
                throw new NotFoundException("No questions available");
            }
            Collections.shuffle(questionIds);
            shuffledQuestions.addAll(questionIds);
        }
        Integer questionId = shuffledQuestions.poll();
        return genericRepository.findById(questionId)
                .map(entity -> modelMapper.map(entity, questionDtoClass))
                .orElseThrow(() -> new NotFoundException("No questions available"));
    }
    
    @Override
    public  QUES getRandomQuestionByOblastName(String oblastName) throws NotFoundException {
        if (shuffledQuestions.isEmpty()) {
            List<Integer> questionIds = genericRepository.findAllQuestionIdsByOblastName(oblastName);
            if (questionIds.isEmpty()) {
                throw new NotFoundException("No questions available");
            }
            Collections.shuffle(questionIds); //Svaki ID ce biti na random poziciji ...
            shuffledQuestions.addAll(questionIds);
        }
        
        Integer questionId = shuffledQuestions.poll();
        
        return genericRepository.findById(questionId)
                .map(entity -> modelMapper.map(entity, questionDtoClass))
                .orElseThrow(() -> new NotFoundException("No questions available"));
    }
    
    
    @Override
    public abstract Boolean isCorrectAnswer(Integer questionId, ANSW answer);
    
    @Override
    public abstract AnswerResponse checkAnswer(ANSW answer);
    

    
    
}
