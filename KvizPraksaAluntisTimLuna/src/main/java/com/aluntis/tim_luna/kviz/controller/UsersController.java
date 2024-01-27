package com.aluntis.tim_luna.kviz.controller;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.models.Users;
import com.aluntis.tim_luna.kviz.models.UsersRequest;
import com.aluntis.tim_luna.kviz.services.UsersService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("admins-management/users")
public class UsersController extends CrudController<Integer, UsersRequest, Users> {
    
    public UsersService usersService;
    
    public UsersController(UsersService usersService){
        super(usersService, Users.class);
        this.usersService = usersService;
    }
    
}
