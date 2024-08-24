package com.gestion.asistencia.controller;

import com.gestion.asistencia.dto.UserDto;
import com.gestion.asistencia.entity.UserInfo;
import com.gestion.asistencia.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
    UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping()
    @Operation(summary = "Get all users")
    ResponseEntity<List<UserDto>> all() {
        return new ResponseEntity<>(userService.getAll(), HttpStatus.OK);
    }

    @PostMapping()
    @Operation(summary = "Create new user")
    ResponseEntity<UserDto> create(@RequestBody UserDto newUser) {
        return new ResponseEntity<>(userService.createUser(newUser), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get User by id")
    ResponseEntity<UserInfo> getUser(@PathVariable Long id) {
        return new ResponseEntity<>(userService.getUser(id), HttpStatus.OK);
    }

    @PutMapping("/{dni}")
    @Operation(summary = "Update User by dni")
    ResponseEntity<UserDto> updateUser(@RequestBody UserDto user, @PathVariable Long dni) {
        userService.updateUser(user, dni);
        user.setDni(dni);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }




}