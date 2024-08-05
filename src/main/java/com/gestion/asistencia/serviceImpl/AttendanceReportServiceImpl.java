package com.gestion.asistencia.serviceImpl;

import com.gestion.asistencia.entity.AttendanceReport;
import com.gestion.asistencia.entity.UserInfo;
import com.gestion.asistencia.enums.Status;
import com.gestion.asistencia.exception.AlreadyExistException;
import com.gestion.asistencia.exception.NotFoundException;
import com.gestion.asistencia.repository.AttendanceReportRepository;
import com.gestion.asistencia.service.AttendanceReportService;
import com.gestion.asistencia.service.AttendanceService;
import com.gestion.asistencia.service.StudentService;
import org.springframework.beans.NotReadablePropertyException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
class AttendanceReportServiceImpl implements AttendanceReportService {
    @Autowired
    AttendanceReportRepository reportRepository;

    @Autowired
    StudentService studentService;

    @Autowired
    AttendanceService attendanceService;

    @Override
    public AttendanceReport create() {
        // TODO Deberia poder crear reporte cualquier dia, recibir por parametro
        LocalDate date = LocalDate.now();
        AttendanceReport report = new AttendanceReport();
        // TODO, deberia controlar que NO exista reporte para la fecha
        // de existir actualiza? creo que mejor hago el update del reporte en otro metodo
        // TODO controlar que hayan asistencias para ese dia
        if (attendanceService.getAttendancesByDate(date).size() == 0){
            throw new NotFoundException("There are no Attendance for this date: " + date);
        }
        report.setDate(date);
        report.setTotal_students(studentService.getCountEnabledStudents());
        // TODO calcular esudiantes ausentes
        report.setExcused_absent(attendanceService.countStudentsByStatusAndDate(Status.EXCUSED, date));
        // TODO calcular ausents justificados
        return reportRepository.save(report);
    }
}