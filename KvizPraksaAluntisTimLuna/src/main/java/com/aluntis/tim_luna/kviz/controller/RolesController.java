package com.aluntis.tim_luna.kviz.controller;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.models.Roles;
import com.aluntis.tim_luna.kviz.models.RolesRequest;
import com.aluntis.tim_luna.kviz.services.RolesService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("admins-management/roles")
public class RolesController extends CrudController<Integer, RolesRequest, Roles> {
    
    public RolesController(RolesService rolesService){
        super(rolesService, Roles.class);
    }
}
