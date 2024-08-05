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
public class AttendanceUpdateDto {
    private Long student_dni;

    private String status;

    private LocalDate date;

    private String justification;

    public Attendance toEntity() {
        Attendance attendance = new Attendance();
        attendance.setStatus(Status.valueOf(this.status));
        attendance.setDate(this.date);
        attendance.setJustification(Justification.valueOf(this.justification));
        return attendance;
    }

}
