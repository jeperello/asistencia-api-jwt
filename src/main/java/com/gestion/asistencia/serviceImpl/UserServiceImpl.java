package com.gestion.asistencia.serviceImpl;


import com.gestion.asistencia.entity.MyUserDetails;
import com.gestion.asistencia.entity.UserInfo;
import com.gestion.asistencia.exception.AlreadyExistException;
import com.gestion.asistencia.exception.NotFoundException;
import com.gestion.asistencia.repository.UserRepository;
import com.gestion.asistencia.service.UserService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
class UserServiceImpl implements UserService, UserDetailsService {
    @Autowired
    UserRepository repository;

    @Override
    public List<UserInfo> getAll() {
        return repository.findAll();
    }

    @Override
    public UserInfo createUser(UserInfo newUser) {
        Optional<UserInfo> userExist = repository.findById(newUser.getDni());
        if (userExist.isPresent()){
            throw new AlreadyExistException("User dni", newUser.getDni().toString());
        }
        return repository.save(newUser);
    }

    @Override
    public UserInfo getUser(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException(id, "User"));
    }

    @Override
    public UserInfo updateUser(UserInfo newUser, Long id) {
        return repository.findById(id)
                .map(user -> {     // TODO add all data to update
                    user.setFirstName(newUser.getFirstName());
                    return repository.save(newUser);
                })
                .orElseThrow(() -> new NotFoundException(id, "User"));
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {
        repository.findById(id).orElseThrow(() -> new NotFoundException(id, "User"));
        repository.deleteById(id);
    }

    @Override
    public UserDetails loadUserByDni(Long id) throws UsernameNotFoundException {
       return repository.findByDni(id)
                .map(userInfo ->  new MyUserDetails(userInfo))
                .orElseThrow(() -> new UsernameNotFoundException("User " + id + "is not found"));
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return null;
    }
}