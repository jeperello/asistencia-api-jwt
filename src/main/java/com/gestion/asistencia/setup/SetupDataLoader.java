package com.gestion.asistencia.setup;

import com.gestion.asistencia.entity.Role;
import com.gestion.asistencia.entity.UserInfo;
import com.gestion.asistencia.enums.Roles;
import com.gestion.asistencia.repository.RoleRepository;
import com.gestion.asistencia.repository.UserRepository;
import com.gestion.asistencia.service.RoleService;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

// DATOS DE PRUEBA se cargan al inicio de la ejecucion de la api
@Component
public class SetupDataLoader implements
        ApplicationListener<ContextRefreshedEvent> {
    private static final Logger log = LoggerFactory.getLogger(SetupDataLoader.class);
    private final String sRole = Roles.ROLE_STUDENT.getValue();
    boolean alreadySetup = false;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private RoleService roleService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void onApplicationEvent(ContextRefreshedEvent event) {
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
        user.setPassword(passwordEncoder.encode("password123"));
        user.setNationality("argentino");
        user.setEmail("test@test.com");
        user.setRole(adminRole);
        log.info("Preloading " + userRepository.save(user));
    }

    private void createStudent() {
        Role studentRole = roleRepository.findByName(sRole);
        UserInfo user = new UserInfo();
        user.setDni(33333333L);
        user.setFirstName("Faustino");
        user.setLastName("Sarmiento");
        user.setPassword(passwordEncoder.encode("password123"));
        user.setNationality("argentino");
        user.setEmail("student@test.com");
        user.setRole(studentRole);
        log.info("Preloading " + userRepository.save(user));
    }

    private void createStudent2() {
        Role studentRole = roleRepository.findByName(sRole);
        UserInfo user = new UserInfo();
        user.setDni(43333333L);
        user.setFirstName("Faustino");
        user.setLastName("Sarmiento");
        user.setPassword(passwordEncoder.encode("password123"));
        user.setNationality("argentino");
        user.setEmail("student@test.com");
        user.setRole(studentRole);
        log.info("Preloading " + userRepository.save(user));
    }

    private void createStudent3() {
        Role studentRole = roleRepository.findByName(sRole);
        UserInfo user = new UserInfo();
        user.setDni(31595945L);
        user.setFirstName("Jorge");
        user.setLastName("Perello");
        user.setPassword(passwordEncoder.encode("password123"));
        user.setNationality("argentino");
        user.setEmail("student@test.com");
        user.setRole(studentRole);
        log.info("Preloading " + userRepository.save(user));
    }

}
