package com.aluntis.tim_luna.kviz.controller;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.models.TrueFalsePitanje;
import com.aluntis.tim_luna.kviz.models.TrueFalsePitanjeRequest;
import com.aluntis.tim_luna.kviz.services.TrueFalsePitanjeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("admins-management/tf-pitanje")
public class TrueFalsePitanjeController extends CrudController<Integer, TrueFalsePitanjeRequest, TrueFalsePitanje> {
    
    private final TrueFalsePitanjeService trueFalsePitanjeService;
    
    public TrueFalsePitanjeController(TrueFalsePitanjeService trueFalsePitanjeService) {
        super(trueFalsePitanjeService, TrueFalsePitanje.class);
        this.trueFalsePitanjeService = trueFalsePitanjeService;
    }
    
    @GetMapping("/oblast/{id}")
    public List<TrueFalsePitanje> getAllTrueFalsePitanjeByOblastId(@PathVariable Integer id){
        return trueFalsePitanjeService.getAllTrueFalsePitanjeByOblastId(id);
    }

}
