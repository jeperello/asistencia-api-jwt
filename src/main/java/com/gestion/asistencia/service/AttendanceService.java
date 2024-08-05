package com.gestion.asistencia.service;

import com.gestion.asistencia.dto.AttendanceDto;
import com.gestion.asistencia.entity.Attendance;
import com.gestion.asistencia.enums.Justification;

import java.util.List;

public interface AttendanceService {
    List<Attendance> getAll();
    Attendance create(AttendanceDto attendance);
    List<Attendance> getAllAttendancesByStudentId(Long dni);
    Attendance update(AttendanceDto attendance);
    void justifyGroupAttendance(Justification justification, Boolean checkRain);
    void createAttendanceGroup(List<AttendanceDto> attendanceList);
}
