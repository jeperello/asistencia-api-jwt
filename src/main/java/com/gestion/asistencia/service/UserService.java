package com.gestion.asistencia.service;

import com.gestion.asistencia.entity.UserInfo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.List;

public interface UserService {
    List<UserInfo> getAll();
    UserInfo createUser(UserInfo newUser);
    UserInfo getUser(Long id);
    UserInfo updateUser(UserInfo newUser, Long id);
    void deleteUser(Long id);
    UserDetails loadUserByDni(Long id) throws UsernameNotFoundException;
}
