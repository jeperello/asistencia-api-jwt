package com.gestion.asistencia.setup;

import com.gestion.asistencia.entity.Role;
import com.gestion.asistencia.entity.UserInfo;
import com.gestion.asistencia.repository.RoleRepository;
import com.gestion.asistencia.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class SetupDataLoader implements
        ApplicationListener<ContextRefreshedEvent> {
    boolean alreadySetup = false;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Override
    @Transactional
    public void onApplicationEvent(ContextRefreshedEvent event) {

        createRoleIfNotFound("ROLE_ADMIN", "User Admin");
        createRoleIfNotFound("ROLE_STUDENT", "Students users");
        createRoleIfNotFound("ROLE_TEACHER", "Teacher users");
        createRoleIfNotFound("ROLE_PRECEPTOR", "Teacher users");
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

        alreadySetup = true;
    }

    @Transactional
    Role createRoleIfNotFound(String name, String description) {
        Role role = roleRepository.findByName(name);
        if (role == null) {
            role = new Role(name, description);
            roleRepository.save(role);
        }
        return role;
    }
}
