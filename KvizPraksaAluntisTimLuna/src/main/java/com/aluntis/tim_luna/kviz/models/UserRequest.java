package com.aluntis.tim_luna.kviz.models;

import lombok.Data;

@Data
public class UserRequest {
    
    private String email;
    private String ime;
    private String prezime;
    private String password;
}
