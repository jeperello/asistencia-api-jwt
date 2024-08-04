package com.gestion.asistencia.service;

import com.gestion.asistencia.entity.UserInfo;

import java.util.List;

public interface StudentService {
    List<UserInfo> getAllStudents();
    UserInfo createStudent(UserInfo newUser);
    List<UserInfo> getEnabledStudents();
    UserInfo getStudent(Long id);
    void disableStudent(Long id);

    Integer getCountEnabledStudents();
}
