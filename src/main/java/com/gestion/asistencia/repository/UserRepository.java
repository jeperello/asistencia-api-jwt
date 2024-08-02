package com.gestion.asistencia.repository;

import com.gestion.asistencia.entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserInfo, Long> {
    Optional<UserInfo> findByEmail(String email);
    UserInfo findByDni(Long dni);
}
