package com.aluntis.tim_luna.kviz.controller;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.models.SpajalicaPitanje;
import com.aluntis.tim_luna.kviz.models.SpajalicaPitanjeRequest;
import com.aluntis.tim_luna.kviz.repositories.SpajalicaPitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.SpajalicaPitanjeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/s-pitanje")
public class SpajalicaPitanjeController extends CrudController<Integer, SpajalicaPitanjeRequest, SpajalicaPitanje> {
    
    public SpajalicaPitanjeController(SpajalicaPitanjeService spajalicaPitanjeService){
        super(spajalicaPitanjeService, SpajalicaPitanje.class);
    }
    
}
