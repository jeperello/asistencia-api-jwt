package com.gestion.asistencia.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(
		prePostEnabled = true,
		securedEnabled = true,
		jsr250Enabled = true)
public class WebSecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
				.authorizeHttpRequests((requests) -> requests
						.requestMatchers("/", "/home").permitAll()
						.requestMatchers("/admin/**").hasRole("ADMIN")
						.anyRequest().authenticated()
				)
				.formLogin((form) -> form
						.loginPage("/login")
						.permitAll()
				)
				.logout((logout) -> logout.permitAll());

		return http.build();
	}

	@Bean
	public UserDetailsService userDetailsService() {
		UserDetails admin =	User.withDefaultPasswordEncoder()
						.username("admin")
						.password("password123")
						.roles("ADMIN")
						.build();

		UserDetails student = User.withDefaultPasswordEncoder()
				.username("student")
				.password("password123")
				.roles("STUDENT")
				.build();

		UserDetails preceptor = User.withDefaultPasswordEncoder()
				.username("preceptor")
				.password("password123")
				.roles("PRECEPTOR")
				.build();

		UserDetails teacher = User.withDefaultPasswordEncoder()
				.username("teacher")
				.password("password123")
				.roles("TEACHER")
				.build();

		return new InMemoryUserDetailsManager(admin, student, preceptor, teacher);
	}
}