package com.gestion.asistencia.controller;

import com.gestion.asistencia.entity.UserInfo;
import com.gestion.asistencia.service.StudentService;
import com.gestion.asistencia.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
@RequestMapping("/student")
class StudentController {
    @Autowired
    StudentService studentService;

    @Autowired
    UserService userService;

    @GetMapping()
    ResponseEntity<List<UserInfo>> getAll() {
        return new ResponseEntity<>(studentService.getAllStudents(), HttpStatus.OK);
    }

    // Este metodo sera uno de los utilizados para las asistencias
    @GetMapping("/enabled")
    ResponseEntity<List<UserInfo>> getEnabled() {
        return new ResponseEntity<>(studentService.getEnabledStudents(), HttpStatus.OK);
    }

    // 3 Crear user con role student
    @PostMapping()
    ResponseEntity<UserInfo> create(@RequestBody UserInfo newUser) {
        return new ResponseEntity<>(studentService.createStudent(newUser), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    ResponseEntity<UserInfo> getStudent(@PathVariable Long id) {
        return new ResponseEntity<>(studentService.getStudent(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    ResponseEntity<UserInfo> updateStudent(@RequestBody UserInfo user, @PathVariable Long id) {
        userService.updateUser(user, id);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    //Deshabilitar student
    @PutMapping("disable/{id}")
    ResponseEntity disableStudent(@PathVariable Long id) {
        studentService.disableStudent(id);
        return new ResponseEntity<>("Student "+id+" was Disabled", HttpStatus.OK);
    }
}