package com.ravi.springsecurity.service;

import com.ravi.springsecurity.dto.UserRegisterRequestDTO;
import com.ravi.springsecurity.dto.UserRegisterResponseDTO;
import com.ravi.springsecurity.entity.Role;
import com.ravi.springsecurity.entity.User;
import com.ravi.springsecurity.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    private UserRepository userRepository;

    private PasswordEncoder passwordEncoder;
    private  RoleService roleService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, RoleService roleService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleService = roleService;
    }

    public UserRegisterResponseDTO registerUser(UserRegisterRequestDTO userRegisterRequestDTO) {
        User user = new User();
        user.setEnabled(true);
        user.setUserName(userRegisterRequestDTO.getUserName());
        String encodedPassword = passwordEncoder.encode(userRegisterRequestDTO.getPassword());
        user.setPassword(encodedPassword);

        Role role=roleService.getRolefromRoleName("ROLE_USER");
        user.getUserRole().add(role);

        userRepository.save(user);

        UserRegisterResponseDTO userRegisterResponseDTO = new UserRegisterResponseDTO();
        userRegisterResponseDTO.setUserName(userRegisterRequestDTO.getUserName());
        userRegisterResponseDTO.setMessage("User Register SuccessFully !!");
        userRegisterResponseDTO.setRole(role.getRoleName());


        return userRegisterResponseDTO;


    }

}
