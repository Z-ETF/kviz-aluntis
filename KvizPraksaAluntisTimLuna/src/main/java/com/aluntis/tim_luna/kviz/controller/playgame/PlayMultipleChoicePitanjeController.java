package com.aluntis.tim_luna.kviz.controller.playgame;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.base.QuestionService;
import com.aluntis.tim_luna.kviz.base.QuestionServiceImpl;
import com.aluntis.tim_luna.kviz.models.entities.MultipleChoicePitanjeEntity;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.MultipleChoicePitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.MultipleChoicePitanjeQuestion;
import com.aluntis.tim_luna.kviz.services.MultipleChoicePitanjeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("users-play/mc-play")
public class PlayMultipleChoicePitanjeController extends CrudController<Integer ,MultipleChoicePitanjeAnswer, MultipleChoicePitanjeQuestion> {
    
    private final QuestionService<MultipleChoicePitanjeAnswer, MultipleChoicePitanjeEntity, MultipleChoicePitanjeQuestion> questionService;

    public PlayMultipleChoicePitanjeController(MultipleChoicePitanjeService multipleChoicePitanjeService,
                                               QuestionService<MultipleChoicePitanjeAnswer,
                                                       MultipleChoicePitanjeEntity,
                                                       MultipleChoicePitanjeQuestion> questionService){
        super(multipleChoicePitanjeService, MultipleChoicePitanjeQuestion.class);
        this.questionService = questionService;
    }
    
    @GetMapping("/question")
    public MultipleChoicePitanjeQuestion getRandomQuestion(){
        return questionService.getRandomQuestion();
    }
    
    @GetMapping("/question/{oblastName}")
    public MultipleChoicePitanjeQuestion getRandomQuestionByOblastName(@PathVariable String oblastName){
        return questionService.getRandomQuestionByOblastName(oblastName);
    }
    
    @PostMapping("/answer")
    public AnswerResponse checkAnswer(@RequestBody MultipleChoicePitanjeAnswer userAnswer) {
        return questionService.checkAnswer(userAnswer);
    }
}
