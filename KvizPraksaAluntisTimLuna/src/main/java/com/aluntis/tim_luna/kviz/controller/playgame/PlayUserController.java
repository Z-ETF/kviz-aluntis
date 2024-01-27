package com.aluntis.tim_luna.kviz.controller.playgame;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.models.questions.UsersInformation;
import com.aluntis.tim_luna.kviz.models.questions.UsersScore;
import com.aluntis.tim_luna.kviz.services.UsersService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("users-play")
public class PlayUserController extends CrudController<Integer, UsersScore, UsersInformation> {
    
    
    private final UsersService usersService;
    
    public PlayUserController(UsersService usersService){
        super(usersService, UsersInformation.class);
        this.usersService = usersService;
    }
    
    @GetMapping("/users-information/{id}")
    public UsersInformation getUserInformation(@PathVariable Integer id){
        return usersService.findById(id, UsersInformation.class);
    }
    
    @PutMapping("/set-score")
    public UsersInformation resetScore(@RequestBody UsersScore usersScore){
         return usersService.resetUserScore(usersScore);
    }
    
    
}
