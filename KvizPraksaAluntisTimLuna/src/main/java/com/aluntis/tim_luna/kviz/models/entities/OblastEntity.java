package com.aluntis.tim_luna.kviz.models.entities;

import com.aluntis.tim_luna.kviz.base.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Objects;

@Data
@Entity
@Table(name = "oblast")
public class OblastEntity implements BaseEntity<Integer> {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;
    @Basic
    @Column(name = "naziv", nullable = false, length = 255)
    private String naziv;
    @Basic
    @Column(name = "opis", nullable = true, length = 255)
    private String opis;
    @Basic
    @Column(name = "aktivno", nullable = false)
    private Byte aktivno;
    @OneToMany(mappedBy = "oblast")
    @JsonIgnore
    private List<MultipleChoicePitanjeEntity> multipleChoicePitanje;
    @OneToMany(mappedBy = "oblast")
    @JsonIgnore
    private List<SingleChoicePitanjeEntity> singleChoicePitanje;
    @OneToMany(mappedBy = "oblast")
    @JsonIgnore
    private List<SpajalicaPitanjeEntity> spajalicaPitanje;
    @OneToMany(mappedBy = "oblast")
    @JsonIgnore
    private List<TrueFalsePitanjeEntity> trueFalsePitanje;
    
}
