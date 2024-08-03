package com.gestion.asistencia.controller;

import com.gestion.asistencia.entity.Role;
import com.gestion.asistencia.exception.NotFoundException;
import com.gestion.asistencia.service.RoleService;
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

// TODO a mi parecer SOLO UN ADMIN deberia tener acceso a este controlador.
@RestController
@RequestMapping("/role")
class RoleController {
    @Autowired
    RoleService service;

    @GetMapping()
    ResponseEntity<List<Role>> all() {
        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);
    }

    @PostMapping()
    ResponseEntity<Role> create(@RequestBody Role newRole) {
        return new ResponseEntity<>(service.createRole(newRole), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    ResponseEntity getRole(@PathVariable Long id) {
        return new ResponseEntity<>(service.getRole(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    ResponseEntity updateRole(@RequestBody Role role, @PathVariable Long id) {
        return new ResponseEntity<>(service.updateRole(role, id), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    ResponseEntity deleteRole(@PathVariable Long id) {
        service.deleteRole(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}