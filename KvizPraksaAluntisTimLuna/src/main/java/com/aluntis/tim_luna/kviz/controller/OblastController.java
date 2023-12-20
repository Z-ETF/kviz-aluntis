package com.aluntis.tim_luna.kviz.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aluntis.tim_luna.kviz.entity.Oblast;
import com.aluntis.tim_luna.kviz.service.OblastService;

@RestController
@RequestMapping("/api")
public class OblastController {
	@Autowired
	OblastService oblastService;
	
	//za GET zahtjev
	@GetMapping("/oblasti")
	public List<Oblast> sveOblasti() {
		return oblastService.getOblasti();
	}
	
	//TO DO: dodati odgovarajuce metode za POST, PUT i DELETE
}
