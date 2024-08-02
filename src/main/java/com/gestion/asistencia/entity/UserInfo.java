package com.gestion.asistencia.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class UserInfo {
// El nombre User es una de las palabras reservadas por H2, por eso queda como UserInfo
    @Id
    @Basic(optional = false)
    @Column(name = "dni", unique=true, nullable = false)
    private Long dni;

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String nationality;
    private boolean enabled;
    private boolean tokenExpired;

    @JsonIgnore
    @OneToOne
    private Role role;
}