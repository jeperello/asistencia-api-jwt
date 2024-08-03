package com.gestion.asistencia.service;


import com.gestion.asistencia.entity.Role;

import java.util.List;

public interface RoleService {
    List<Role> getAll();
    Role createRole(Role newRole);
    Role getRole(Long id);
    Role updateRole(Role newRolee, Long id);
    void deleteRole(Long id);
    Role createRoleIfNotFound(String name, String description);
}
