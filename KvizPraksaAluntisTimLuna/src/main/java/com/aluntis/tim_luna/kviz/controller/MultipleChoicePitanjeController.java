package com.aluntis.tim_luna.kviz.controller;

import com.aluntis.tim_luna.kviz.base.GenericController;
import com.aluntis.tim_luna.kviz.models.MultipleChoicePitanjeRequest;
import com.aluntis.tim_luna.kviz.models.MultipleChoicePitanje;
import com.aluntis.tim_luna.kviz.services.MultipleChoicePitanjeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("admins-management/mc-pitanje")
public class MultipleChoicePitanjeController extends GenericController<Integer, MultipleChoicePitanjeRequest, MultipleChoicePitanje> {
    
    public MultipleChoicePitanjeController(MultipleChoicePitanjeService multipleChoicePitanjeService){
        super(multipleChoicePitanjeService, MultipleChoicePitanje.class);
    }
    
}
