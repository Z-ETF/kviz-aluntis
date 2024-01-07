package com.aluntis.tim_luna.kviz.controller;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.models.Oblast;
import com.aluntis.tim_luna.kviz.models.OblastRequest;
import com.aluntis.tim_luna.kviz.repositories.OblastEntityRepository;
import com.aluntis.tim_luna.kviz.services.OblastService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/oblast")
public class OblastController extends CrudController<Integer, OblastRequest, Oblast> {
    
    public OblastController(OblastService oblastService){
        super(oblastService, Oblast.class);
    }
    
}
