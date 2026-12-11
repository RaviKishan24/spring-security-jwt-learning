package com.ravi.springsecurity.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RoleResponseDto {
    private  String message;
    private  Long roleId;
    private  String role;
}
