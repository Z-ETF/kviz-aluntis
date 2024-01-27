package com.aluntis.tim_luna.kviz.models;

import lombok.Data;

@Data
public class Users {

    private Integer id;
    private String email;
    private String ime;
    private String prezime;
    private String password;
    private String username;
    private Boolean enabled;
    private Integer score;
    private String rolesGrupa;
}
