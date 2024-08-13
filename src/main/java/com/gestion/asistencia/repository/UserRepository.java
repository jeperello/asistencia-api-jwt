package com.gestion.asistencia.repository;

import com.gestion.asistencia.entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserInfo, Long> {
    Optional<UserInfo> findByEmail(String email);
    Optional<UserInfo> findByDni(Long dni);
    List<UserInfo> findByRoleName(String roleName);
    List<UserInfo> findByRoleNameAndEnabled(String value, boolean b);
    UserInfo findByRoleNameAndDni(String role, Long id);
    Optional<UserInfo> findByFirstName(String username);
}
