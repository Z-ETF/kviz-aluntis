package com.aluntis.tim_luna.kviz.models;

import lombok.Data;

@Data
public class User {

    private Integer id;
    private String email;
    private String ime;
    private String prezime;
    private String password;
}
