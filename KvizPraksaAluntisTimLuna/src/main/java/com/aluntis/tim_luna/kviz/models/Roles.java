package com.aluntis.tim_luna.kviz.models;

import com.aluntis.tim_luna.kviz.models.entities.UsersEntity;
import lombok.Data;

import java.util.List;

@Data
public class Roles {
    
    private Integer id;
    private String grupa;
    private List<UsersEntity> users;
    //private List<String> usersPrezime;
}
