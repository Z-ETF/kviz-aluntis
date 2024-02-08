package com.aluntis.tim_luna.kviz.controller.playgame;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.base.QuestionService;
import com.aluntis.tim_luna.kviz.models.entities.SingleChoicePitanjeEntity;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.SingleChoicePitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.SingleChoicePitanjeQuestion;
import com.aluntis.tim_luna.kviz.services.SingleChoicePitanjeService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("users-play/sc-play")
public class PlaySingleChoicePitanjeController extends CrudController<Integer, SingleChoicePitanjeAnswer, SingleChoicePitanjeQuestion> {
    
    private final QuestionService<SingleChoicePitanjeAnswer, SingleChoicePitanjeEntity, SingleChoicePitanjeQuestion> questionService;
    
    public PlaySingleChoicePitanjeController(SingleChoicePitanjeService singleChoicePitanjeService,
                                             QuestionService<SingleChoicePitanjeAnswer,
                                                     SingleChoicePitanjeEntity,
                                                     SingleChoicePitanjeQuestion> questionService) {
        super(singleChoicePitanjeService, SingleChoicePitanjeQuestion.class);
        this.questionService = questionService;
    }
    
    @GetMapping("/question")
    public SingleChoicePitanjeQuestion getRandomQuestion(){
        return questionService.getRandomQuestion();
    }
    
    @GetMapping("/question/{oblastName}")
    public SingleChoicePitanjeQuestion getRandomQuestionByOblastName(@PathVariable String oblastName){
        return questionService.getRandomQuestionByOblastName(oblastName);
    }
    
    @PostMapping("/answer")
    public AnswerResponse checkAnswer(@RequestBody SingleChoicePitanjeAnswer userAnswer) {
        return questionService.checkAnswer(userAnswer);
    }
}
