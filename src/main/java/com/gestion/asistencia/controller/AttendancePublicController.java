package com.gestion.asistencia.controller;

import com.gestion.asistencia.dto.AttendanceDto;
import com.gestion.asistencia.dto.AttendanceUpdateDto;
import com.gestion.asistencia.dto.UserDto;
import com.gestion.asistencia.entity.UserInfo;
import com.gestion.asistencia.enums.Status;
import com.gestion.asistencia.service.AttendanceService;
import com.gestion.asistencia.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("public/student")
@Tag(name = "Student Public API", description = "Student Public API")
class AttendancePublicController {
    @Autowired
    AttendanceService attendanceService;

    @Autowired
    UserService userService;

    @GetMapping("attendances/{dni}")
    @Operation(summary = "Get All of the Attendance of the Student", description = "Get attendance by student dni")
    @Parameters({@Parameter(name = "dni", description = "Student dni", required = true)})
    public ResponseEntity<?> getAttendanceByStudentId(@PathVariable Long dni) {
        return ResponseEntity.ok(attendanceService.getAllAttendancesByStudentId(dni));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get User by id")
    ResponseEntity<UserInfo> getUser(@PathVariable("id") Long id) {
        return new ResponseEntity<>(userService.getUser(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update User by id")
    ResponseEntity<UserDto> updateUser(@RequestBody UserDto user, @PathVariable Long dni) {
        userService.updateUser(user, dni);
        user.setDni(dni);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

}