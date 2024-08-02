package com.gestion.asistencia.controller;

import com.gestion.asistencia.entity.UserInfo;
import com.gestion.asistencia.service.UserService;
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

@RestController
@RequestMapping("/user")
class UserController {
    @Autowired
    UserService service;

    @GetMapping()
    List<UserInfo> all() {
        return service.getAll();
    }

    @PostMapping()
    UserInfo create(@RequestBody UserInfo newUser) {
        return service.createUser(newUser);
    }

    @GetMapping("/{id}")
    UserInfo getUser(@PathVariable Long id) {
        return service.getUser(id);
    }

    @PutMapping("/{id}")
    UserInfo updateRole(@RequestBody UserInfo user, @PathVariable Long id) {
        return service.updateUser(user, id);
    }

    @DeleteMapping("/{id}")
    void deleteRole(@PathVariable Long id) {
        service.deleteUser(id);
    }
}