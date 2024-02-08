package com.aluntis.tim_luna.kviz.models.questions;

import com.aluntis.tim_luna.kviz.base.Identifiable;
import lombok.Data;

@Data
public class MultipleChoicePitanjeAnswer implements Identifiable {
    
    private Integer id;
    private String tacanOdgovor;
    
    @Override
    public Integer getId(){
        return id;
    }
}
