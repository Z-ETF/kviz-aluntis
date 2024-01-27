package com.aluntis.tim_luna.kviz.controller.playgame;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.models.questions.AnswerResponse;
import com.aluntis.tim_luna.kviz.models.questions.SpajalicaPitanjeAnswer;
import com.aluntis.tim_luna.kviz.models.questions.SpajalicaPitanjeQuestion;
import com.aluntis.tim_luna.kviz.services.SpajalicaPitanjeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("users-play/spajalica-play")
public class PlaySpajalicaPitanjeController extends CrudController<Integer, SpajalicaPitanjeAnswer, SpajalicaPitanjeQuestion> {

        private final SpajalicaPitanjeService spajalicaPitanjeService;

        public PlaySpajalicaPitanjeController(SpajalicaPitanjeService spajalicaPitanjeService){
                super(spajalicaPitanjeService, SpajalicaPitanjeQuestion.class);
                this.spajalicaPitanjeService = spajalicaPitanjeService;
        }

        @GetMapping("/question")
        public SpajalicaPitanjeQuestion getRandomQuestion(){
                return spajalicaPitanjeService.getRandomQuestion();
        }
        
        @PostMapping("/answer")
        public AnswerResponse checkAnswer(@RequestBody SpajalicaPitanjeAnswer userAnswer) {
                return spajalicaPitanjeService.checkAnswer(userAnswer);
        }
        
}
