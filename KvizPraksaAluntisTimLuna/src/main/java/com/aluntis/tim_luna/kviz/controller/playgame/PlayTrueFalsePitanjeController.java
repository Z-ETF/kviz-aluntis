package com.aluntis.tim_luna.kviz.controller.playgame;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.TrueFalsePitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.TrueFalsePitanjeQuestion;
import com.aluntis.tim_luna.kviz.services.TrueFalsePitanjeService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("users-play/tf-play")
public class PlayTrueFalsePitanjeController extends CrudController<Integer, TrueFalsePitanjeAnswer, TrueFalsePitanjeQuestion> {
    
    private final TrueFalsePitanjeService trueFalsePitanjeService;
    
    public PlayTrueFalsePitanjeController(TrueFalsePitanjeService trueFalsePitanjeService){
        super(trueFalsePitanjeService, TrueFalsePitanjeQuestion.class);
        this.trueFalsePitanjeService = trueFalsePitanjeService;
    }
    
    @GetMapping("/question")
    public TrueFalsePitanjeQuestion getRandomQuestion(){
        return trueFalsePitanjeService.getRandomQuestion();
    }
    
    @PostMapping("/answer")
    public AnswerResponse checkAnswer(@RequestBody TrueFalsePitanjeAnswer userAnswer) {
        return trueFalsePitanjeService.checkAnswer(userAnswer);
    }

}