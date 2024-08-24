package com.gestion.asistencia.controller;

import com.gestion.asistencia.dto.UserDto;
import com.gestion.asistencia.entity.UserInfo;
import com.gestion.asistencia.service.StudentService;
import com.gestion.asistencia.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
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
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// TODO SOLO ROLE PRECEPTOR PUEDE EDITAR O CARGAR STUDENT
@RestController
@Tag(name = "Student", description = "Student API only for ADMIN & PRECEPTOR")
@PreAuthorize("hasAnyRole('PRECEPTOR','ADMIN')")
@RequestMapping("/student")
class StudentController {
    @Autowired
    StudentService studentService;

    @Autowired
    UserService userService;

    @GetMapping()
    @Operation(summary = "Get all students")
    ResponseEntity<List<UserInfo>> getAll() {
        return new ResponseEntity<>(studentService.getAllStudents(), HttpStatus.OK);
    }

    // Este metodo sera uno de los utilizados para las asistencias
    @Operation(summary = "Get enabled students")
    @GetMapping("/enabled")
    ResponseEntity<List<UserInfo>> getEnabled() {
        return new ResponseEntity<>(studentService.getEnabledStudents(), HttpStatus.OK);
    }

    // 3 Crear user con role student
    @Operation(summary = "Create new student")
    @PostMapping()
    ResponseEntity<UserInfo> create(@RequestBody UserInfo newUser) {
        return new ResponseEntity<>(studentService.createStudent(newUser), HttpStatus.CREATED);
    }

    @Operation(summary = "Get student by dni")
    @GetMapping("/{dni}")
    ResponseEntity<UserInfo> getStudent(@PathVariable Long dni) {
        return new ResponseEntity<>(studentService.getStudent(dni), HttpStatus.OK);
    }

    @Operation(summary = "Update student by dni")
    @PutMapping("/{dni}")
    ResponseEntity<UserDto> updateStudent(@RequestBody UserDto user, @PathVariable Long dni) {
        userService.updateUser(user, dni);
        user.setDni(dni);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    //Deshabilitar student
    @Operation(summary = "Disabled student by dni")
    @PutMapping("disable/{dni}")
    ResponseEntity disableStudent(@PathVariable Long dni) {
        studentService.disableStudent(dni);
        return new ResponseEntity<>("Student "+dni+" was Disabled", HttpStatus.OK);
    }
}