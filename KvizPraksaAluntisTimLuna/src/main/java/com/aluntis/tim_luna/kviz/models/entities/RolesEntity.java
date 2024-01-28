package com.aluntis.tim_luna.kviz.models.entities;

import com.aluntis.tim_luna.kviz.base.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data
@Entity
@Table(name = "roles")
public class RolesEntity implements BaseEntity<Integer> {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id", nullable = false)
    private Integer id;
    @Basic
    @Column(name = "grupa", nullable = false, length = 45, unique = true)
    private String grupa;
    @OneToMany(mappedBy = "roles")
    @JsonIgnore
    private List<UsersEntity> users;
    
}
