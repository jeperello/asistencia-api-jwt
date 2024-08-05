package com.gestion.asistencia.serviceImpl;

import com.gestion.asistencia.entity.AttendanceReport;
import com.gestion.asistencia.entity.UserInfo;
import com.gestion.asistencia.repository.AttendanceReportRepository;
import com.gestion.asistencia.service.AttendanceReportService;
import com.gestion.asistencia.service.StudentService;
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

    @Override
    public AttendanceReport create() {
        AttendanceReport report = new AttendanceReport();
        // TODO, deberia controlar que NO exista reporte para la fecha
        // de existir actualiza?
        // TODO controlar que hayan asistencias para ese dia
        LocalDate today = LocalDate.now();
        report.setDate(today);
        report.setTotal_students(studentService.getCountEnabledStudents());
        // TODO calcular esudiantes ausentes
        // TODO calcular ausents justificados
        return report;
    }
}