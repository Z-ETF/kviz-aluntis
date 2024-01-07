package com.aluntis.tim_luna.kviz.models;

import lombok.Data;

@Data
public class SpajalicaPitanjeRequest {
    
    private Integer id;
    private String tekstPitanja;
    private String spojkaLijeva1;
    private String spojkaDesna1;
    private String spojkaLijeva2;
    private String spojkaDesna2;
    private String spojkaLijeva3;
    private String spojkaDesna3;
    private String spojkaLijeva4;
    private String spojkaDesna4;
    private String spojkaLijeva5;
    private String spojkaDesna5;
    private Integer oblastId;
}
