package com.aluntis.tim_luna.kviz.services;

import com.aluntis.tim_luna.kviz.base.CrudService;
import com.aluntis.tim_luna.kviz.models.TrueFalsePitanje;

import java.util.List;

public interface TrueFalsePitanjeService extends CrudService<Integer> {
    
    List<TrueFalsePitanje> getAllTrueFalsePitanjeByOblastId(Integer id);
}
