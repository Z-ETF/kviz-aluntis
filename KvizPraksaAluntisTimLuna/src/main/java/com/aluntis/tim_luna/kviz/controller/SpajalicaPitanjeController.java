package com.aluntis.tim_luna.kviz.controller;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.models.SpajalicaPitanje;
import com.aluntis.tim_luna.kviz.models.SpajalicaPitanjeRequest;
import com.aluntis.tim_luna.kviz.services.SpajalicaPitanjeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("admins-management/spajalica-pitanje")
public class SpajalicaPitanjeController extends CrudController<Integer, SpajalicaPitanjeRequest, SpajalicaPitanje> {
    
    private final SpajalicaPitanjeService spajalicaPitanjeService;
    
    public SpajalicaPitanjeController(SpajalicaPitanjeService spajalicaPitanjeService){
        super(spajalicaPitanjeService, SpajalicaPitanje.class);
        this.spajalicaPitanjeService = spajalicaPitanjeService;
    }
    
    @GetMapping("/oblast/{id}")
    public List<SpajalicaPitanje> getAllSpajalicaPitanjeByOblastId(@PathVariable Integer id){
        return spajalicaPitanjeService.getAllSpajalicaPitanjeByOblastId(id);
    }
    
}
