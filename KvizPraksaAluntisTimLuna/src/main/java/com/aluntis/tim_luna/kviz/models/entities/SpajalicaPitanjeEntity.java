package com.aluntis.tim_luna.kviz.models.entities;

import com.aluntis.tim_luna.kviz.base.BaseEntity;
import com.aluntis.tim_luna.kviz.base.IOblastEntity;
import com.aluntis.tim_luna.kviz.base.Identifiable;
import jakarta.persistence.*;
import lombok.*;


@Data
@Entity
@Table(name = "spajalica_pitanje")
public class SpajalicaPitanjeEntity implements BaseEntity<Integer>, Identifiable, IOblastEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;
    @Basic
    @Column(name = "tekst_pitanja", nullable = false, length = 191, unique = true)
    private String tekstPitanja;
    @Basic
    @Column(name = "spojka_lijeva_1", nullable = false, length = 45)
    private String spojkaLijeva1;
    @Basic
    @Column(name = "spojka_desna_1", nullable = false, length = 45)
    private String spojkaDesna1;
    @Basic
    @Column(name = "spojka_lijeva_2", nullable = false, length = 45)
    private String spojkaLijeva2;
    @Basic
    @Column(name = "spojka_desna_2", nullable = false, length = 45)
    private String spojkaDesna2;
    @Basic
    @Column(name = "spojka_lijeva_3", nullable = false, length = 45)
    private String spojkaLijeva3;
    @Basic
    @Column(name = "spojka_desna_3", nullable = false, length = 45)
    private String spojkaDesna3;
    @Basic
    @Column(name = "spojka_lijeva_4", nullable = false, length = 45)
    private String spojkaLijeva4;
    @Basic
    @Column(name = "spojka_desna_4", nullable = false, length = 45)
    private String spojkaDesna4;
    @Basic
    @Column(name = "spojka_lijeva_5", nullable = false, length = 45)
    private String spojkaLijeva5;
    @Basic
    @Column(name = "spojka_desna_5", nullable = false, length = 45)
    private String spojkaDesna5;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "oblast_id", referencedColumnName = "id", nullable = false)
    private OblastEntity oblast;
    
    @Override
    public Integer getId(){
        return id;
    }
    
    @Override
    public OblastEntity getOblast(){
        return this.oblast;
    }
    
}
