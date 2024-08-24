package com.gestion.asistencia.dto;

import com.gestion.asistencia.entity.UserInfo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    private Long dni;
    private String firstName;
    private String lastName;
    private String email;
    private String nationality;


    public UserInfo toEntity(UserDto newUser) {
        return UserInfo.builder().dni(newUser.getDni())
                .email(newUser.getEmail())
                .firstName(newUser.getFirstName())
                .lastName(newUser.getLastName()).build();
    }
}