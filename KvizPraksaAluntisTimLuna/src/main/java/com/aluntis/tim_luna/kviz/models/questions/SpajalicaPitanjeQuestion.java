package com.aluntis.tim_luna.kviz.models.questions;

import lombok.Data;

import java.util.List;

@Data
public class SpajalicaPitanjeQuestion {
    
    private Integer id;
    private String tekstPitanja;
    private List<String> mjesaneSpojkeLijevo;
    private List<String> mjesaneSpojkeDesno;
    
    public SpajalicaPitanjeQuestion(Integer id, String tekstPitanja, List<String> mjesaneSpojkeLijevo, List<String> mjesaneSpojkeDesno) {
        this.id = id;
        this.tekstPitanja = tekstPitanja;
        this.mjesaneSpojkeLijevo = mjesaneSpojkeLijevo;
        this.mjesaneSpojkeDesno = mjesaneSpojkeDesno;
    }
}
