package com.gestion.asistencia.serviceImpl;


import com.gestion.asistencia.dto.UserDto;
import com.gestion.asistencia.entity.MyUserDetails;
import com.gestion.asistencia.entity.UserInfo;
import com.gestion.asistencia.exception.AlreadyExistException;
import com.gestion.asistencia.exception.NotFoundException;
import com.gestion.asistencia.repository.UserRepository;
import com.gestion.asistencia.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor()
class UserServiceImpl implements UserService, UserDetailsService {
    private final UserRepository repository;

    @Override
    public List<UserDto> getAll() {
        return repository.findAll().stream().map(UserInfo::toDTO).toList();
    }

    @Override
    public UserDto createUser(UserDto newUser) {
        Optional<UserInfo> userExist = repository.findById(newUser.getDni());
        if (userExist.isPresent()){
            throw new AlreadyExistException("User dni", newUser.getDni().toString());
        }
        UserInfo user = newUser.toEntity(newUser);
        repository.save(user);
        return newUser;
    }


    @Override
    public UserInfo getUser(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException(id, "User"));
    }

    @Override
    public void updateUser(UserDto newUser, Long id) {
        UserInfo user = repository.findById(id).orElseThrow(() -> new NotFoundException(id, "User"));
        // TODO add all data to update
        if(!newUser.getFirstName().isEmpty()){
            user.setFirstName(newUser.getFirstName());
        }
        if(!newUser.getLastName().isEmpty()){
            user.setLastName(newUser.getLastName());
        }
        repository.save(user);
                /*.map(user -> {
                    if(!newUser.getFirstName().isEmpty()){
                        user.setFirstName(newUser.getFirstName());
                    }
                    // EL MAP Es un metodo de optional, va a retornar esto
                    return repository.save(user);
                })*/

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