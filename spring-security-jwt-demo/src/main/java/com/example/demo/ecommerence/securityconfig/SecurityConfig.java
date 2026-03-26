package com.example.demo.ecommerence.securityconfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.demo.ecommerence.jwtutil.JWTFilter;

@Configuration
public class SecurityConfig {

	@Autowired
	
	private JWTFilter jwtFilter;
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

		http
		.csrf(csrf -> csrf.disable()) // disable CSRF
		.authorizeHttpRequests(auth -> auth
				 .requestMatchers("/auth/login", "/auth/register", "/h2-console/**").permitAll() // correct path
				.requestMatchers("/products/admin").hasRole("ADMIN")
				.requestMatchers("/user").hasRole("USER")
				 .anyRequest().authenticated()
				)
		  // 🔥 Add JWT filter BEFORE default filter
        .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
		return http.build();

	}
	
	@Bean
	public AuthenticationManager authenticationManager(
	        org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration config
	) throws Exception {
	    return config.getAuthenticationManager();
	}
	
	@Bean
	
	public PasswordEncoder passwordEncodr() {
		return new BCryptPasswordEncoder();
	}
	
}
