package com.gestion.asistencia.service;

import com.gestion.asistencia.dto.AttendanceDto;
import com.gestion.asistencia.entity.Attendance;

import java.util.List;

public interface AttendanceService {
    List<Attendance> getAll();
    Attendance create(AttendanceDto attendance);
    List<Attendance> getAllAttendancesByStudentId(Long dni);
}
