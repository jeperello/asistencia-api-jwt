package com.gestion.asistencia.controller;

import com.gestion.asistencia.entity.UserInfo;
import com.gestion.asistencia.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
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
    StudentService service;

    @GetMapping()
    List<UserInfo> getAll() {
        return service.getAllStudents();
    }

    // Este metodo sera uno de los utilizados para las asistencias
    @GetMapping("/enabled")
    List<UserInfo> getEnabled() {
        return service.getEnabledStudents();
    }

    // 3 Crear user con role student
    @PostMapping()
    UserInfo create(@RequestBody UserInfo newUser) {
        return service.createStudent(newUser);
    }

    @GetMapping("/{id}")
    UserInfo getStudent(@PathVariable Long id) {
        return service.getStudent(id);
    }

    @PutMapping("/{id}")
    UserInfo updateStudent(@RequestBody UserInfo user, @PathVariable Long id) {
        return null;
        //return service.updateUser(user, id);
    }

    //Deshabilitar student
    @DeleteMapping("/{id}")
    void disableStudent(@PathVariable Long id) {
        //service.disableStudent(id);
    }
}