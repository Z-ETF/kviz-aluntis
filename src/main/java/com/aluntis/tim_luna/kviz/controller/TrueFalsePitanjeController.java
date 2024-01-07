package com.aluntis.tim_luna.kviz.controller;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.models.TrueFalsePitanje;
import com.aluntis.tim_luna.kviz.models.TrueFalsePitanjeRequest;
import com.aluntis.tim_luna.kviz.repositories.TrueFalsePitanjeEntityRepository;
import com.aluntis.tim_luna.kviz.services.TrueFalsePitanjeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tf-pitanje")
public class TrueFalsePitanjeController extends CrudController<Integer, TrueFalsePitanjeRequest, TrueFalsePitanje> {
    
    public TrueFalsePitanjeController(TrueFalsePitanjeService trueFalsePitanjeService) {
        super(trueFalsePitanjeService, TrueFalsePitanje.class);
    }

}
