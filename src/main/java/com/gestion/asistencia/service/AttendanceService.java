package com.gestion.asistencia.service;

import com.gestion.asistencia.dto.AttendanceDto;
import com.gestion.asistencia.entity.Attendance;
import com.gestion.asistencia.enums.Status;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceService {
    List<AttendanceDto> getAll();
    Attendance create(AttendanceDto attendance);
    List<AttendanceDto> getAllAttendancesByStudentId(Long dni);
    Attendance update(AttendanceDto attendance);
    void justifyEnableGroupAttendances(String justification);
    void createAttendanceGroup(List<AttendanceDto> attendanceList);
    List<AttendanceDto> getAttendancesByDate(LocalDate date);
    Integer countStudentsByStatusAndDate(Status status, LocalDate date);
    void checkRainToJustifyGroup();
}
