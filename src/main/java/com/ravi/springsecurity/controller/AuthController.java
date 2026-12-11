package com.ravi.springsecurity.controller;

import com.ravi.springsecurity.dto.LoginRequestDTO;
import com.ravi.springsecurity.dto.LoginResponseDTO;
import com.ravi.springsecurity.service.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

   private AuthenticationManager authenticationManager;
   private JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequestDTO loginRequestDTO){
        //when you log in with userName and password
        Authentication authenticationRequest= UsernamePasswordAuthenticationToken.unauthenticated(
                loginRequestDTO.getUserName(),
                loginRequestDTO.getPassword()
        );

        Authentication authentication=authenticationManager.authenticate(authenticationRequest);
        String token=jwtService.generateToken(authentication);

        return new LoginResponseDTO(token);


    }
}
