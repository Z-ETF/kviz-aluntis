package com.aluntis.tim_luna.kviz.controller;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.base.CrudJpaService;
import com.aluntis.tim_luna.kviz.exceptions.BadRequestException;
import com.aluntis.tim_luna.kviz.exceptions.NotFoundException;
import com.aluntis.tim_luna.kviz.models.User;
import com.aluntis.tim_luna.kviz.models.UserRequest;
import com.aluntis.tim_luna.kviz.services.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController extends CrudController<Integer, UserRequest, User> {
    
    public UserService userService;
    
    public UserController(UserService userService){
        super(userService, User.class);
        this.userService = userService;
    }
    
}
