package com.gestion.asistencia.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
public class AttendanceReport {
    @Id
    @GeneratedValue
    private Long id;
    private LocalDate date;
    private Integer total_students;
    private Integer students_present;
    private Integer absent_students;
    private Integer excused_absent;

}
