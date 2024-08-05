package com.gestion.asistencia.service;

import com.gestion.asistencia.entity.AttendanceReport;

import java.time.LocalDate;
import java.util.Optional;

public interface AttendanceReportService {
    AttendanceReport create(Optional<LocalDate> date);
    Optional<AttendanceReport> getAttendanceReportByDate(LocalDate date);
}
