package com.aluntis.tim_luna.kviz.models.questions;

import com.aluntis.tim_luna.kviz.base.BaseEntity;
import lombok.Data;

@Data
public class SingleChoicePitanjeAnswer implements BaseEntity<Integer> {
    
    private Integer id;
    private Integer odgovorIgraca;
    
    @Override
    public Integer getId(){
        return id;
    }
}
