package com.ravi.springsecurity.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRegisterResponseDTO {
    private  String userName;
    private  String message;
    private  String role;

}
