package com.ravi.springsecurity.controller;


import com.ravi.springsecurity.dto.UserRegisterRequestDTO;
import com.ravi.springsecurity.dto.UserRegisterResponseDTO;
import com.ravi.springsecurity.service.AuthService;
import com.ravi.springsecurity.service.UserService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private UserService userService;

    private AuthService authService;

    public UserController(UserService userService, AuthService authService) {
        this.userService = userService;
        this.authService = authService;
    }
    //
//    private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

//    @GetMapping("/hello")
//    public String sayHello() {
//        System.out.println(passwordEncoder.encode("Ravi123"));
//
//        System.out.println(passwordEncoder.matches(
//                "Ravi123", "$2a$10$T5XiIj5EeEoNYbJogsD8YOX5LsoZIbQX5hguEmZ.Hqw8k.XlDI0zW"));
//
//        return "Hello";
//
//    }

    @GetMapping("/greet")
    public ResponseEntity<String> greet(Authentication authentication) {
        return ResponseEntity.ok("Hello , you are logged in as : "+authentication.getName());
    }


    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDTO> register(@RequestBody UserRegisterRequestDTO userRegisterRequestDTO) {
        UserRegisterResponseDTO userRegistrationResponse = authService.registerUser(userRegisterRequestDTO);
        return ResponseEntity.ok(userRegistrationResponse);

    }


// the token is not needed when you disable the csrf inside security config (securityFilterChain is this method)
//    @GetMapping("/token")
//    public CsrfToken getToken(CsrfToken csrfToken) {
//        return csrfToken;
//
//    }


}
