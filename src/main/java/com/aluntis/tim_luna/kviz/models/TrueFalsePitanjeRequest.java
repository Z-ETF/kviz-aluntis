package com.aluntis.tim_luna.kviz.models;

import lombok.Data;

@Data
public class TrueFalsePitanjeRequest {
    
    private Integer id;
    private String tesktPitanja;
    private String slika;
    private Byte tacanOdgovor;
    private Integer oblastId;
}
