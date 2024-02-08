package com.aluntis.tim_luna.kviz.controller;

import com.aluntis.tim_luna.kviz.base.GenericController;
import com.aluntis.tim_luna.kviz.models.SingleChoicePitanje;
import com.aluntis.tim_luna.kviz.models.SingleChoicePitanjeRequest;
import com.aluntis.tim_luna.kviz.services.SingleChoicePitanjeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("admins-management/sc-pitanje")
public class SingleChoicePitanjeController extends GenericController<Integer, SingleChoicePitanjeRequest, SingleChoicePitanje> {
    
    public SingleChoicePitanjeController(SingleChoicePitanjeService singleChoicePitanjeService){
        super(singleChoicePitanjeService, SingleChoicePitanje.class);
    }
    
}
