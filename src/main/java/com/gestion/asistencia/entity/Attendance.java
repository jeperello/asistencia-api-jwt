package com.gestion.asistencia.entity;

import com.gestion.asistencia.dto.AttendanceDto;
import com.gestion.asistencia.enums.Justification;
import com.gestion.asistencia.enums.Status;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
public class Attendance {
    @Id
    @GeneratedValue
    private Long id;

    // TODO Nice to have, me gustaria guardar el id del que toma la asistencia
    @ManyToOne(fetch = FetchType.EAGER, optional = true)
    private UserInfo author_id;

    @ManyToOne(optional = false)
    private UserInfo student;

    @Enumerated(EnumType.STRING)
    private Status status;

    private LocalDate date;
    @Enumerated(EnumType.STRING)
    private Justification justification;

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setJustification(Justification justification) {
        this.justification = justification;
    }

    public AttendanceDto toDTO() {
        return new AttendanceDto(student.getDni(), status, date, justification);
    }


}
