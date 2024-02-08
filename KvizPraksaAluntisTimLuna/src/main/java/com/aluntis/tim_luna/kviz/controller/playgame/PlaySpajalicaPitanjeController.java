package com.aluntis.tim_luna.kviz.controller.playgame;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.base.QuestionService;
import com.aluntis.tim_luna.kviz.models.entities.SpajalicaPitanjeEntity;
import com.aluntis.tim_luna.kviz.models.questions.*;
import com.aluntis.tim_luna.kviz.services.SpajalicaPitanjeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("users-play/spajalica-play")
public class PlaySpajalicaPitanjeController extends CrudController<Integer, SpajalicaPitanjeAnswer, SpajalicaPitanjeQuestion> {
        
        private final QuestionService<SpajalicaPitanjeAnswer, SpajalicaPitanjeEntity, SpajalicaPitanjeQuestion> questionService;
        
        public PlaySpajalicaPitanjeController( SpajalicaPitanjeService spajalicaPitanjeService, QuestionService<SpajalicaPitanjeAnswer,
                SpajalicaPitanjeEntity,
                SpajalicaPitanjeQuestion> questionService){
                super(spajalicaPitanjeService, SpajalicaPitanjeQuestion.class);
                this.questionService = questionService;
        }

        @GetMapping("/question")
        public SpajalicaPitanjeQuestion getRandomQuestion(){
                return questionService.getRandomQuestion();
        }
        
        @PostMapping("/answer")
        public AnswerResponse checkAnswer(@RequestBody SpajalicaPitanjeAnswer userAnswer) {
                return questionService.checkAnswer(userAnswer);
        }
        
}
