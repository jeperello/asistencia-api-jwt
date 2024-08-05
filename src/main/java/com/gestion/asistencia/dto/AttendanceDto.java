package com.gestion.asistencia.dto;

import com.gestion.asistencia.entity.Attendance;
import com.gestion.asistencia.enums.Justification;
import com.gestion.asistencia.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceDto {
    private Long student_dni;

    private Status status;

    private LocalDate date;

    private Justification justification;

    public Attendance toEntity() {
        Attendance attendance = new Attendance();
        attendance.setStatus(this.status);
        attendance.setDate(this.date);
        attendance.setJustification(this.justification);
        return attendance;
    }

}
