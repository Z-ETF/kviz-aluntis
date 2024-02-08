package com.aluntis.tim_luna.kviz.controller;

import com.aluntis.tim_luna.kviz.base.GenericController;
import com.aluntis.tim_luna.kviz.models.SpajalicaPitanje;
import com.aluntis.tim_luna.kviz.models.SpajalicaPitanjeRequest;
import com.aluntis.tim_luna.kviz.services.SpajalicaPitanjeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("admins-management/spajalica-pitanje")
public class SpajalicaPitanjeController extends GenericController<Integer, SpajalicaPitanjeRequest, SpajalicaPitanje> {
    
    public SpajalicaPitanjeController(SpajalicaPitanjeService spajalicaPitanjeService){
        super(spajalicaPitanjeService, SpajalicaPitanje.class);
    }

    
}
