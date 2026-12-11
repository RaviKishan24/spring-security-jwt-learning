package com.ravi.springsecurity.controller;

import com.ravi.springsecurity.dto.RoleResponseDto;
import com.ravi.springsecurity.entity.Role;
import com.ravi.springsecurity.service.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/roles")
public class RoleController {
    private RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping()
    public ResponseEntity<RoleResponseDto> createRole(@RequestBody Role role){
      RoleResponseDto roleResponseDto=roleService.createRole(role);
      return  ResponseEntity.ok(roleResponseDto);
    }
}
