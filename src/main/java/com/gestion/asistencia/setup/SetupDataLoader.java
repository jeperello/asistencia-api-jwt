package com.gestion.asistencia.setup;

import com.gestion.asistencia.entity.Role;
import com.gestion.asistencia.entity.UserInfo;
import com.gestion.asistencia.enums.Roles;
import com.gestion.asistencia.repository.RoleRepository;
import com.gestion.asistencia.repository.UserRepository;
import com.gestion.asistencia.service.RoleService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

// DATOS DE PRUEBA se cargan al inicio de la ejecucion de la api
@Component
public class SetupDataLoader implements
        ApplicationListener<ContextRefreshedEvent> {
    private final String sRole = Roles.ROLE_STUDENT.getValue();
    boolean alreadySetup = false;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private RoleService roleService;

    @Override
    @Transactional
    public void onApplicationEvent(ContextRefreshedEvent event) {
        // TODO CREAR ENUM ROLES TYPE
        roleService.createRoleIfNotFound("ROLE_ADMIN", "User Admin");
        roleService.createRoleIfNotFound("ROLE_STUDENT", "Students users");
        roleService.createRoleIfNotFound("ROLE_TEACHER", "Teacher users");
        roleService.createRoleIfNotFound("ROLE_PRECEPTOR", "Teacher users");
        createAdmin();
        createStudent();
        createStudent2();
        createStudent3();
        alreadySetup = true;
    }

    private void createAdmin() {
        Role adminRole = roleRepository.findByName("ROLE_ADMIN");

        UserInfo user = new UserInfo();
        user.setDni(31312323L);
        user.setFirstName("Jorge");
        user.setLastName("Perello");
        // TODO revisar error Encoder
        //user.setPassword(passwordEncoder.encode("test"));
        user.setNationality("argentino");
        user.setPassword("test");
        user.setEmail("test@test.com");
        user.setRole(adminRole);
        userRepository.save(user);
    }

    private void createStudent() {
        Role studentRole = roleRepository.findByName(sRole);

        UserInfo user = new UserInfo();
        user.setDni(33333333L);
        user.setFirstName("Faustino");
        user.setLastName("Sarmiento");
        // TODO revisar error Encoder
        //user.setPassword(passwordEncoder.encode("test"));
        user.setNationality("argentino");
        user.setPassword("test");
        user.setEmail("student@test.com");
        user.setRole(studentRole);
        userRepository.save(user);
    }

    private void createStudent2() {
        Role studentRole = roleRepository.findByName(sRole);

        UserInfo user = new UserInfo();
        user.setDni(43333333L);
        user.setFirstName("Faustino");
        user.setLastName("Sarmiento");
        // TODO revisar error Encoder
        //user.setPassword(passwordEncoder.encode("test"));
        user.setNationality("argentino");
        user.setPassword("test");
        user.setEmail("student@test.com");
        user.setRole(studentRole);
        userRepository.save(user);
    }

    private void createStudent3() {
        Role studentRole = roleRepository.findByName(sRole);

        UserInfo user = new UserInfo();
        user.setDni(31595945L);
        user.setFirstName("Jorge");
        user.setLastName("Perello");
        // TODO revisar error Encoder
        //user.setPassword(passwordEncoder.encode("test"));
        user.setNationality("argentino");
        user.setPassword("test");
        user.setEmail("student@test.com");
        user.setRole(studentRole);
        userRepository.save(user);
    }

}
