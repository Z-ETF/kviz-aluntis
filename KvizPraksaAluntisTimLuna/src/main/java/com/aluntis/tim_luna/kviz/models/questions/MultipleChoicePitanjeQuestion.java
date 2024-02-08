package com.aluntis.tim_luna.kviz.models.questions;

import lombok.Data;

@Data
public class MultipleChoicePitanjeQuestion {
    
    private Integer id;
    private String tekstPitanja;
    private String slika;
    private String odgovor1;
    private String odgovor2;
    private String odgovor3;
    private String odgovor4;
    private String odgovor5;
    private String odgovor6;
    private String oblastNaziv;
    
    
}
