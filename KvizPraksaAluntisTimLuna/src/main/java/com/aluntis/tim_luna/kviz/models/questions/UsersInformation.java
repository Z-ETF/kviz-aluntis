package com.aluntis.tim_luna.kviz.models.questions;

import lombok.Data;

@Data
public class UsersInformation {
    
    private Integer id;
    private String ime;
    private String prezime;
    private String username;
    private Boolean enabled;
    private Integer score;
}
