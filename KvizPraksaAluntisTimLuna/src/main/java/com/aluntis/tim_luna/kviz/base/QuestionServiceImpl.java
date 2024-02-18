package com.aluntis.tim_luna.kviz.base;

import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.entities.TrueFalsePitanjeEntity;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.repositories.GenericRepository;
import com.aluntis.tim_luna.kviz.services.UsersService;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.stream.Collectors;

public abstract class QuestionServiceImpl<ANSW extends BaseEntity<Integer>, ENTY extends BaseEntity<Integer> & BaseOblastEntity, QUES, T>  implements QuestionService<ANSW, QUES> {
    
    private final ModelMapper modelMapper;
    private final Class<QUES> questionDtoClass;
    private final GenericRepository<ENTY, Integer> genericRepository;
    private final UsersService usersService;
    
    private final Queue<Integer> shuffledQuestions = new LinkedList<>();
    private String currentCategory = null; // Pracenje trenutne kategorije
    
    
    public QuestionServiceImpl(GenericRepository<ENTY, Integer> genericRepository, ModelMapper modelMapper, Class<QUES> questionDtoClass, UsersService usersService) {
        this.modelMapper = modelMapper;
        this.questionDtoClass = questionDtoClass;
        this.genericRepository = genericRepository;
        this.usersService = usersService;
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
    public QUES getRandomQuestionByOblastName(String oblastName) throws NotFoundException {
        //Provjeravamo da li je doslo do promjene oblasti
        if (!oblastName.equals(currentCategory) || shuffledQuestions.isEmpty()) {
            currentCategory = oblastName; // Update trenutne oblasti
            shuffledQuestions.clear(); // Ciscenje za novu oblast
            
            // Punjenje za novu oblast
            List<Integer> questionIds = genericRepository.findAllQuestionIdsByOblastName(oblastName);
            if (questionIds.isEmpty()) {
                throw new NotFoundException("No questions available in category: " + oblastName);
            }
            Collections.shuffle(questionIds); // Shuffle IDs
            shuffledQuestions.addAll(questionIds);
        }
        Integer questionId = shuffledQuestions.poll();
        return genericRepository.findById(questionId)
                .map(entity -> modelMapper.map(entity, questionDtoClass))
                .orElseThrow(() -> new NotFoundException("Question not found with ID: " + questionId));
    }
    
    @Override
    public abstract Boolean isCorrectAnswer(Integer questionId, ANSW answer);
    
    //@Override
    public abstract T findTacanOdgovorById(Integer questionId);
    
    
    //Zbog razlicitih tipova polja tacanOdgovor
    @Override
    public AnswerResponse<T> checkAnswer(ANSW answer){
        boolean isCorrect = isCorrectAnswer(answer.getId(), answer);
        
        AnswerResponse<T> response = new AnswerResponse<T>();
        response.setIsCorrect(isCorrect);
        
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        if (isCorrect) {
            usersService.incrementScore(username);
        }
        
        response.setScore(usersService.getUserScore(username));
        response.setTacanOdgovor(findTacanOdgovorById(answer.getId()));
        
        return response;
    }
    

    
}
