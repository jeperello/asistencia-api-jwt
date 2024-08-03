package com.gestion.asistencia.serviceImpl;

import com.gestion.asistencia.exception.AlreadyExistException;
import com.gestion.asistencia.exception.NotFoundException;
import com.gestion.asistencia.entity.Role;
import com.gestion.asistencia.repository.RoleRepository;
import com.gestion.asistencia.service.RoleService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
class RoleServiceImpl implements RoleService {
    @Autowired
    RoleRepository repository;

    @Override
    public List<Role> getAll() {
        return repository.findAll();
    }

    @Override
    public Role createRole(Role newRole) {
        Role role = repository.findByName(newRole.getName());
        if (role != null) {
            throw new AlreadyExistException("Role", newRole.getName());
        }
        return repository.save(newRole);
    }

    @Override
    public Role getRole(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException(id, "Role"));
    }

    @Override
    public Role updateRole(Role newRole, Long id) {
        return repository.findById(id)
                .map(role -> {
                    role.setName(newRole.getName());
                    role.setDescription(newRole.getDescription());
                    return repository.save(newRole);
                })
                .orElseThrow(() -> new NotFoundException(id, "Role"));
    }

    @Override
    public void deleteRole(Long id) {
        repository.findById(id).orElseThrow(() -> new NotFoundException(id, "Role"));
        repository.deleteById(id);
    }

    @Override
    @Transactional
    public Role createRoleIfNotFound(String name, String description) {
        Role role = repository.findByName(name);
        if (role == null) {
            role = new Role(name, description);
            repository.save(role);
        }
        return role;
    }
}