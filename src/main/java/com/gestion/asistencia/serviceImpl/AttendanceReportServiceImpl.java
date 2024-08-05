package com.gestion.asistencia.serviceImpl;

import com.gestion.asistencia.entity.AttendanceReport;
import com.gestion.asistencia.enums.Status;
import com.gestion.asistencia.exception.NotFoundException;
import com.gestion.asistencia.repository.AttendanceReportRepository;
import com.gestion.asistencia.service.AttendanceReportService;
import com.gestion.asistencia.service.AttendanceService;
import com.gestion.asistencia.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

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
        // controlar que hayan asistencias para ese dia
        if (attendanceService.getAttendancesByDate(date).size() == 0){
            throw new NotFoundException("There are no Attendance for this date: " + date);
        }
        report.setDate(date);
        report.setTotal_students(studentService.getCountEnabledStudents());
        // calcular presentes: total de presentes + llegados tarde
        report.setStudents_present(attendanceService.countStudentsByStatusAndDate(Status.PRESENT, date)+
                attendanceService.countStudentsByStatusAndDate(Status.LATE, date));
        // calcular esudiantes ausentes
        report.setAbsent_students(attendanceService.countStudentsByStatusAndDate(Status.NOT_EXCUSED, date));
        // calcular ausents justificados
        report.setExcused_absent(attendanceService.countStudentsByStatusAndDate(Status.EXCUSED, date));
        return reportRepository.save(report);
    }
}