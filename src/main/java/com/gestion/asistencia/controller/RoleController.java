package com.gestion.asistencia.controller;

import com.gestion.asistencia.entity.Role;
import com.gestion.asistencia.service.RoleService;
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

// TODO a mi parecer SOLO UN ADMIN deberia tener acceso a este controlador.
@RestController
@RequestMapping("/role")
class RoleController {
    @Autowired
    RoleService service;

    @GetMapping()
    List<Role> all() {
        return service.getAll();
    }

    @PostMapping()
    Role create(@RequestBody Role newRole) {
        return service.createRole(newRole);
    }

    @GetMapping("/{id}")
    Role getRole(@PathVariable Long id) {
        return service.getRole(id);
    }

    @PutMapping("/{id}")
    Role updateRole(@RequestBody Role role, @PathVariable Long id) {
        return service.updateRole(role, id);
    }

    @DeleteMapping("/{id}")
    void deleteRole(@PathVariable Long id) {
        service.deleteRole(id);
    }
}