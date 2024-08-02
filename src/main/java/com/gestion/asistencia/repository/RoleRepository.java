package com.gestion.asistencia.repository;

import com.gestion.asistencia.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
