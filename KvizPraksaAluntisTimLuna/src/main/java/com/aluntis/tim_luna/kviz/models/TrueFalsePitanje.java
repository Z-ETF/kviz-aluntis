package com.aluntis.tim_luna.kviz.models;

import lombok.Data;

@Data
public class TrueFalsePitanje {
    
    private Integer id;
    private String tesktPitanja;
    private String slika;
    private Byte tacanOdgovor;
    private String oblastNaziv;
}
