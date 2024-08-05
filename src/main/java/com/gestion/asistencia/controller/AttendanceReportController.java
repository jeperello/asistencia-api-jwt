package com.gestion.asistencia.controller;

import com.gestion.asistencia.dto.AttendanceDto;
import com.gestion.asistencia.entity.Attendance;
import com.gestion.asistencia.entity.AttendanceReport;
import com.gestion.asistencia.enums.Justification;
import com.gestion.asistencia.service.AttendanceReportService;
import com.gestion.asistencia.service.AttendanceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/attendance_report")
@Tag(name = "Attendance report")
class AttendanceReportController {
    @Autowired
    AttendanceReportService reportService;

    //TODO Crear reporte sera por dia, si no se especifica fecha se hara al dia de hoy
    @Operation(summary = "Create Attendance report")
    @PostMapping()
    ResponseEntity<AttendanceReport> create() {
        return new ResponseEntity<>(reportService.create(), HttpStatus.CREATED);
    }

    // TODO ver reportepor dia



    // TODO hacer el actualizar reporte, por si se desea cambiar alguna falta de algun dia, se deberia poder actualizar


    // TODO descargar reporte en archivo json


}