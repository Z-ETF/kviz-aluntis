package com.aluntis.tim_luna.kviz.models.entities;

import com.aluntis.tim_luna.kviz.base.BaseEntity;
import com.aluntis.tim_luna.kviz.base.IOblastEntity;
import com.aluntis.tim_luna.kviz.base.Identifiable;
import com.aluntis.tim_luna.kviz.models.Oblast;
import jakarta.persistence.*;
import lombok.*;


@Data
@Entity
@Table(name = "multiple _choice_pitanje")
public class MultipleChoicePitanjeEntity implements BaseEntity<Integer>, Identifiable, IOblastEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id; //Bilo Object type, pa sam prebacio Integer
    @Basic
    @Column(name = "tekst_pitanja", nullable = false, length = 191, unique = true)
    private String tekstPitanja;
    @Basic
    @Column(name = "slika", nullable = true, length = 1024)
    private String slika;
    @Basic
    @Column(name = "odgovor_1", nullable = false, length = 255)
    private String odgovor1;
    @Basic
    @Column(name = "odgovor_2", nullable = false, length = 255)
    private String odgovor2;
    @Basic
    @Column(name = "odgovor_3", nullable = false, length = 255)
    private String odgovor3;
    @Basic
    @Column(name = "odgovor_4", nullable = false, length = 255)
    private String odgovor4;
    @Basic
    @Column(name = "odgovor_5", nullable = false, length = 45)
    private String odgovor5;
    @Basic
    @Column(name = "odgovor_6", nullable = false, length = 45)
    private String odgovor6;
    @Basic
    @Column(name = "tacan_odgovor", nullable = false, length = 4)
    private String tacanOdgovor;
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
