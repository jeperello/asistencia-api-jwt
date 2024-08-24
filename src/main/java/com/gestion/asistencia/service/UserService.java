package com.gestion.asistencia.service;

import com.gestion.asistencia.dto.UserDto;
import com.gestion.asistencia.entity.UserInfo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.List;
import java.util.stream.Stream;

public interface UserService {
    List<UserDto> getAll();
    UserDto createUser(UserDto newUser);
    UserInfo getUser(Long id);
    void updateUser(UserDto newUser, Long dni);
    void deleteUser(Long id);
    UserDetails loadUserByDni(Long id) throws UsernameNotFoundException;
}
