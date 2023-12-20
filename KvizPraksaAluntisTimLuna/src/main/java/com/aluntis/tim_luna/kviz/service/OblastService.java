package com.aluntis.tim_luna.kviz.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aluntis.tim_luna.kviz.entity.Oblast;
import com.aluntis.tim_luna.kviz.repository.OblastRepository;

@Service
public class OblastService {
	@Autowired
	OblastRepository oblastRepository;
	
	//za GET metodu u kontroleru
	public List<Oblast> getOblasti(){
		return oblastRepository.findAll();
	}
	
	//TO DO: dodati odgovarajuce metode za POST, PUT i DELETE
}
