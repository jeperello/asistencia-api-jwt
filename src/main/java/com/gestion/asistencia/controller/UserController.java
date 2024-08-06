package com.gestion.asistencia.controller;

import com.gestion.asistencia.entity.UserInfo;
import com.gestion.asistencia.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
// TODO este controller solo deberia tener acceso el admin de la api
@RestController
@RequestMapping("admin/user")
@Tag(name = "User", description = "User API only for ADMIN")
class UserController {
    @Autowired
    UserService service;

    @GetMapping()
    @Operation(summary = "Get all users")
    ResponseEntity<List<UserInfo>> all() {
        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);
    }

    @PostMapping()
    @Operation(summary = "Create new Role")
    ResponseEntity<UserInfo> create(@RequestBody UserInfo newUser) {
        return new ResponseEntity<>(service.createUser(newUser), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get User by id")
    ResponseEntity<UserInfo> getUser(@PathVariable Long id) {
        return new ResponseEntity<>(service.getUser(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update User by id")
    ResponseEntity<UserInfo> updateUser(@RequestBody UserInfo user, @PathVariable Long id) {
        return new ResponseEntity<>(service.updateUser(user, id), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete User by id")
    ResponseEntity deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}