package com.aluntis.tim_luna.kviz.controller;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.models.SingleChoicePitanje;
import com.aluntis.tim_luna.kviz.models.SingleChoicePitanjeRequest;
import com.aluntis.tim_luna.kviz.repositories.SingleChoicePitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.SingleChoicePitanjeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sc-pitanje")
public class SingleChoicePitanjeController extends CrudController<Integer, SingleChoicePitanjeRequest, SingleChoicePitanje> {
    
    public SingleChoicePitanjeController(SingleChoicePitanjeService singleChoicePitanjeService){
        super(singleChoicePitanjeService, SingleChoicePitanje.class);
    }
    
}
