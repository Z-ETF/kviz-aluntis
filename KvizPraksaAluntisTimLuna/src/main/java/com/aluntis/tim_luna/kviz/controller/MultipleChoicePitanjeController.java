package com.aluntis.tim_luna.kviz.controller;

import com.aluntis.tim_luna.kviz.base.CrudController;
import com.aluntis.tim_luna.kviz.models.MultipleChoicePitanjeRequest;
import com.aluntis.tim_luna.kviz.models.MultipleChoicePitanje;
import com.aluntis.tim_luna.kviz.services.MultipleChoicePitanjeService;
import com.aluntis.tim_luna.kviz.services.TrueFalsePitanjeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("admins-management/mc-pitanje")
public class MultipleChoicePitanjeController extends CrudController<Integer, MultipleChoicePitanjeRequest, MultipleChoicePitanje> {
    
    private final MultipleChoicePitanjeService multipleChoicePitanjeService;
    
    public MultipleChoicePitanjeController(MultipleChoicePitanjeService multipleChoicePitanjeService){
        super(multipleChoicePitanjeService, MultipleChoicePitanje.class);
        this.multipleChoicePitanjeService = multipleChoicePitanjeService;
    }
    
    @GetMapping("/oblast/{id}")
    public List<MultipleChoicePitanje> getAllMultipleChoicePitanjeByOblastId(@PathVariable Integer id){
        return multipleChoicePitanjeService.getAllMultipleChoicePitanjeByOblastId(id);
    }
}
