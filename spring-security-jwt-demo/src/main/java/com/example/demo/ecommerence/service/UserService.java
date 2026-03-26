package com.example.demo.ecommerence.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.ecommerence.repository.UserRepository;
import com.example.demo.ecommerence.userDTO.UserDTO;
import com.example.demo.ecommerence.userentity.UserEntity;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private org.modelmapper.ModelMapper modelMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserEntity saveUser(UserDTO dto) {

        Optional<UserEntity> existingUser = repo.findByUserNamee(dto.getUserNamee());

        if (existingUser.isPresent()) {
            throw new RuntimeException("User already exists");
        }

        // map DTO → Entity
        UserEntity user = modelMapper.map(dto, UserEntity.class);

        // 🔥 encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        UserEntity savedUser=   repo.save(user);
        System.out.println("user saved in db successfully :" + savedUser.getUserNamee());
		return savedUser;
    }
}