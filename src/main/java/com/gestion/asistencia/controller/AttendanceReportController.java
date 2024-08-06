package com.gestion.asistencia.controller;

import com.gestion.asistencia.entity.AttendanceReport;
import com.gestion.asistencia.service.AttendanceReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.Optional;

@RestController
@RequestMapping("/attendance_report")
@PreAuthorize("hasAnyRole('PRECEPTOR','ADMIN', 'TEACHER')")
@Tag(name = "Attendance report NOT FOR STUDENTS")
class AttendanceReportController {
    @Autowired
    AttendanceReportService reportService;

    //Crear reporte sera por dia, si no se especifica fecha se hara al dia de hoy
    @Operation(summary = "Create Attendance report")
    @PostMapping()
    ResponseEntity<AttendanceReport> create(@RequestBody Optional<LocalDate> date) {
        return new ResponseEntity<>(reportService.create(date), HttpStatus.CREATED);
    }

    //  ver reportepor dia
    @GetMapping("/date/{date}")
    @Operation(summary = "Get Attendance report by Date", description = "Get Attendance report")
    @Parameters({@Parameter(name = "date", description = "Date", required = true)})
    public ResponseEntity<?> getAttendanceReportByDate(@PathVariable LocalDate date) {
        return new ResponseEntity<>(reportService.getAttendanceReportByDate(date), HttpStatus.OK);
    }

    // TODO hacer el actualizar reporte, por si se desea cambiar alguna falta de algun dia, quizas el alumno justifica despues la falta? se deberia poder actualizar


    // TODO descargar reporte en archivo json

}