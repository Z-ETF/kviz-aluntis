package com.aluntis.tim_luna.kviz.controller;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.models.MultipleChoicePitanje;
import com.aluntis.tim_luna.kviz.models.SingleChoicePitanje;
import com.aluntis.tim_luna.kviz.models.SingleChoicePitanjeRequest;
import com.aluntis.tim_luna.kviz.services.SingleChoicePitanjeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("admins-management/sc-pitanje")
public class SingleChoicePitanjeController extends CrudController<Integer, SingleChoicePitanjeRequest, SingleChoicePitanje> {
    
    private final SingleChoicePitanjeService singleChoicePitanjeService;
    
    public SingleChoicePitanjeController(SingleChoicePitanjeService singleChoicePitanjeService){
        super(singleChoicePitanjeService, SingleChoicePitanje.class);
        this.singleChoicePitanjeService = singleChoicePitanjeService;
    }
    
    @GetMapping("/oblast/{id}")
    public List<SingleChoicePitanje> getAllMultipleChoicePitanjeByOblastId(@PathVariable Integer id){
        return singleChoicePitanjeService.getAllSingleChoicePitanjeByOblastId(id);
    }
}
