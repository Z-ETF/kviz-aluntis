package com.aluntis.tim_luna.kviz.controller;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.models.MultipleChoicePitanjeRequest;
import com.aluntis.tim_luna.kviz.models.MultipleChoicePitanje;
import com.aluntis.tim_luna.kviz.repositories.MultipleChoicePitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.MultipleChoicePitanjeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mc-pitanje")
public class MultipleChoicePitanjeController extends CrudController<Integer, MultipleChoicePitanjeRequest, MultipleChoicePitanje> {
    
    
    public MultipleChoicePitanjeController(MultipleChoicePitanjeService multipleChoicePitanjeService){
        super(multipleChoicePitanjeService, MultipleChoicePitanje.class);
    }
}
