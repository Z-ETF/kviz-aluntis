package com.aluntis.tim_luna.kviz.models.questions;

import com.aluntis.tim_luna.kviz.base.BaseEntity;
import lombok.Data;

@Data
public class TrueFalsePitanjeAnswer implements BaseEntity<Integer> {
    
    private Integer id;
    private Byte odgovorIgraca;
}
