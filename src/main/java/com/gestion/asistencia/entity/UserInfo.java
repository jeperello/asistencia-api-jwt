package com.gestion.asistencia.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.gestion.asistencia.dto.AttendanceDto;
import com.gestion.asistencia.dto.UserDto;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class UserInfo {
    // El nombre User es una de las palabras reservadas por H2, por eso queda como UserInfo
    // Esta tabla guardara los datos de todos los usuarios, y los diferenciare por el role.
    // No lo vi necesario.
    @Id
    @Basic(optional = false)
    @Column(name = "dni", unique=true, nullable = false)
    private Long dni;

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String nationality;
    @JsonIgnore
    private boolean enabled = true;
    @JsonIgnore
    private boolean tokenExpired;

    @JsonIgnore
    @ManyToOne(cascade = CascadeType.ALL)
    private Role role;

    public UserDto toDTO() {
        return UserDto.builder().dni(dni)
                .firstName(firstName)
                .lastName(lastName)
                .email(email)
                .nationality(nationality).build();
    }
}