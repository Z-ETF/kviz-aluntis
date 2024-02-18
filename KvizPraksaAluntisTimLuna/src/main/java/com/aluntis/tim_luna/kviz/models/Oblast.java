package com.aluntis.tim_luna.kviz.models;

import lombok.Data;

@Data
public class Oblast {
    
    private Integer id;
    private String naziv;
    private String opis;
    private Boolean aktivno;
}
