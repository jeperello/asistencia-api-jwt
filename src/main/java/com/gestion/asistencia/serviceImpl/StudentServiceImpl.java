package com.gestion.asistencia.serviceImpl;


import com.gestion.asistencia.entity.Role;
import com.gestion.asistencia.entity.UserInfo;
import com.gestion.asistencia.enums.Roles;
import com.gestion.asistencia.exception.AlreadyExistException;
import com.gestion.asistencia.exception.NotFoundException;
import com.gestion.asistencia.repository.RoleRepository;
import com.gestion.asistencia.repository.UserRepository;
import com.gestion.asistencia.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
class StudentServiceImpl implements StudentService {
    private final String sRole = Roles.ROLE_STUDENT.getValue();
    @Autowired
    UserRepository userRepository;
    @Autowired
    RoleRepository roleRepository;
    @Override
    public List<UserInfo> getAllStudents() {
        return userRepository.findByRoleName(sRole);
    }

    @Override
    public UserInfo createStudent(UserInfo newUser) {
        Optional<UserInfo> userExist = userRepository.findById(newUser.getDni());
        if (userExist.isPresent()){
            throw new AlreadyExistException("Student dni", newUser.getDni().toString());
        }
        Role studentRole = roleRepository.findByName(sRole);
        newUser.setRole(studentRole);
        return userRepository.save(newUser);
    }

    @Override
    public UserInfo getStudent(Long id) {
        return userRepository.findByRoleNameAndDni(sRole, id);
    }

    @Override
    public void disableStudent(Long id) {
        Optional<UserInfo> userExist = Optional.ofNullable(userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(id, "Student")));
        UserInfo student = userExist.get();
        student.setEnabled(false);
        userRepository.save(student);
    }

    @Override
    public List<UserInfo> getEnabledStudents() {
        return userRepository.findByRoleNameAndEnabled(sRole, true);
    }

    @Override
    public Integer getCountEnabledStudents() {
        return userRepository.findByRoleNameAndEnabled(sRole, true).size();
    }
}