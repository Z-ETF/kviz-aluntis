package com.aluntis.tim_luna.kviz.controller.playgame;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.base.QuestionService;
import com.aluntis.tim_luna.kviz.models.entities.TrueFalsePitanjeEntity;
import com.aluntis.tim_luna.kviz.models.questions.*;
import com.aluntis.tim_luna.kviz.services.TrueFalsePitanjeService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("users-play/tf-play")
public class PlayTrueFalsePitanjeController extends CrudController<Integer, TrueFalsePitanjeAnswer, TrueFalsePitanjeQuestion> {
    
    
    private final QuestionService<TrueFalsePitanjeAnswer, TrueFalsePitanjeEntity, TrueFalsePitanjeQuestion> questionService;
    
    public PlayTrueFalsePitanjeController(TrueFalsePitanjeService trueFalsePitanjeService, QuestionService<TrueFalsePitanjeAnswer,
            TrueFalsePitanjeEntity,
            TrueFalsePitanjeQuestion> questionService){
        super(trueFalsePitanjeService, TrueFalsePitanjeQuestion.class);
        this.questionService = questionService;
    }
    
    @GetMapping("/question")
    public TrueFalsePitanjeQuestion getRandomQuestion(){
        return questionService.getRandomQuestion();
    }
    
    @GetMapping("/question/{oblastName}")
    public TrueFalsePitanjeQuestion getRandomQuestionByOblastName(@PathVariable String oblastName){
        return questionService.getRandomQuestionByOblastName(oblastName);
    }
    
    @PostMapping("/answer")
    public AnswerResponse checkAnswer(@RequestBody TrueFalsePitanjeAnswer userAnswer) {
        return questionService.checkAnswer(userAnswer);
    }

}