package com.aluntis.tim_luna.kviz.controller.playgame;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.SingleChoicePitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.SingleChoicePitanjeQuestion;
import com.aluntis.tim_luna.kviz.services.SingleChoicePitanjeService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("users-play/sc-play")
public class PlaySingleChoicePitanjeController extends CrudController<Integer, SingleChoicePitanjeAnswer, SingleChoicePitanjeQuestion> {
    
    private final SingleChoicePitanjeService singleChoicePitanjeService;
    
    public PlaySingleChoicePitanjeController(SingleChoicePitanjeService singleChoicePitanjeService) {
        super(singleChoicePitanjeService, SingleChoicePitanjeQuestion.class);
        this.singleChoicePitanjeService = singleChoicePitanjeService;
    }
    
    @GetMapping("/question")
    public SingleChoicePitanjeQuestion getRandomQuestion(){
        return singleChoicePitanjeService.getRandomQuestion();
    }
    
    @PostMapping("/answer")
    public AnswerResponse checkAnswer(@RequestBody SingleChoicePitanjeAnswer userAnswer) {
        return singleChoicePitanjeService.checkAnswer(userAnswer);
    }
}
