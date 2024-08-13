package com.gestion.asistencia.provider;

import com.gestion.asistencia.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class CustomAuthenticationProvider implements AuthenticationProvider {

    @Autowired
    private UserService userService;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        try{
            long dni = Long.parseLong(authentication.getName());
            UserDetails userDetails = userService.loadUserByDni(dni);
            // TODO validar PASSWORD
            return new UsernamePasswordAuthenticationToken(userDetails.getUsername(), userDetails.getPassword(), userDetails.getAuthorities());
        }catch (UsernameNotFoundException e){
            throw new UsernameNotFoundException("Invalid Credentials");
        }
        catch (NumberFormatException e){
            throw new UsernameNotFoundException("Invalid Credentials please write your dni.");
        }
        catch (Exception e){
            throw new UsernameNotFoundException("There is some problem with Credentials.");
        }
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}