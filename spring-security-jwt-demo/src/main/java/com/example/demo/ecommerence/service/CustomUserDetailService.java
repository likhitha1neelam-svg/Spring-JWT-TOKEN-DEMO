package com.example.demo.ecommerence.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.ecommerence.repository.UserRepository;
import com.example.demo.ecommerence.userentity.UserEntity;

@Service
public class CustomUserDetailService implements UserDetailsService {

	@Autowired
	UserRepository repo;
	
	//  Load user from DB
	

	@Override
	public UserDetails loadUserByUsername(String userNamee) throws UsernameNotFoundException {
		UserEntity userEntity =repo.findByUserNamee(userNamee).orElseThrow(()-> new RuntimeException("user not found"));
		
		
				return new User(userEntity.getUserNamee(), 
						userEntity.getPassword(), 
						List.of(new SimpleGrantedAuthority(userEntity.getRole().name()))); //role
	}

}
