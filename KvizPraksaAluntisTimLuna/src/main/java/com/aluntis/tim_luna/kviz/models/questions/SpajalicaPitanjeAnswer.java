package com.aluntis.tim_luna.kviz.models.questions;

import com.aluntis.tim_luna.kviz.base.Identifiable;
import lombok.Data;

@Data
public class SpajalicaPitanjeAnswer implements Identifiable {
    
    private Integer id;
    private String spojkaLijeva;
    private String spojkaDesna;
    
}
