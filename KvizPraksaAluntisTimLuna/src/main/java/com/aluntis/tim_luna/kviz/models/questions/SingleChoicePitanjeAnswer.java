package com.aluntis.tim_luna.kviz.models.questions;

import com.aluntis.tim_luna.kviz.base.Identifiable;
import lombok.Data;

@Data
public class SingleChoicePitanjeAnswer implements Identifiable {
    
    private Integer id;
    private Integer tacanOdgovor;
    
    @Override
    public Integer getId(){
        return id;
    }
}
