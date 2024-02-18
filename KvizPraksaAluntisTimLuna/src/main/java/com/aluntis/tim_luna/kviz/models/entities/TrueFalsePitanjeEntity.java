package com.aluntis.tim_luna.kviz.models.entities;

import com.aluntis.tim_luna.kviz.base.BaseEntity;
import com.aluntis.tim_luna.kviz.base.BaseOblastEntity;
import jakarta.persistence.*;
import lombok.*;


@Data
@Entity
@Table(name = "true_false_pitanje")
public class TrueFalsePitanjeEntity implements BaseEntity<Integer>, BaseOblastEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;
    @Basic
    @Column(name = "teskt_pitanja", nullable = false, length = 255, unique = true)
    private String tesktPitanja;
    @Basic
    @Column(name = "slika", nullable = true, length = 4096)
    private String slika;
    @Basic
    @Column(name = "tacan_odgovor", nullable = false)
    private Byte tacanOdgovor;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "oblast_id", referencedColumnName = "id", nullable = false)
    private OblastEntity oblast;
    

}
