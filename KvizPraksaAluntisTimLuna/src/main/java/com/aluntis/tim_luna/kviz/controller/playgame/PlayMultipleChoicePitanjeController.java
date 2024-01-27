package com.aluntis.tim_luna.kviz.controller.playgame;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.MultipleChoicePitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.MultipleChoicePitanjeQuestion;
import com.aluntis.tim_luna.kviz.services.MultipleChoicePitanjeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("users-play/mc-play")
public class PlayMultipleChoicePitanjeController extends CrudController<Integer ,MultipleChoicePitanjeAnswer, MultipleChoicePitanjeQuestion> {
    
    private final MultipleChoicePitanjeService multipleChoicePitanjeService;
    
    public PlayMultipleChoicePitanjeController(MultipleChoicePitanjeService multipleChoicePitanjeService){
        super(multipleChoicePitanjeService, MultipleChoicePitanjeQuestion.class);
        this.multipleChoicePitanjeService = multipleChoicePitanjeService;
    }
    
    @GetMapping("/question")
    public MultipleChoicePitanjeQuestion getRandomQuestion(){
        return multipleChoicePitanjeService.getRandomQuestion();
    }
    
    @PostMapping("/answer")
    public AnswerResponse checkAnswer(@RequestBody MultipleChoicePitanjeAnswer userAnswer) {
        return multipleChoicePitanjeService.checkAnswer(userAnswer);
    }
}
