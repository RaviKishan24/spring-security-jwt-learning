package com.ravi.springsecurity.service;

import com.ravi.springsecurity.dto.RoleResponseDto;
import com.ravi.springsecurity.entity.Role;
import com.ravi.springsecurity.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RoleService {
    private RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;

    }

    public RoleResponseDto createRole(Role role) {
        Role role1 = roleRepository.save(role);

        RoleResponseDto roleResponseDto = new RoleResponseDto();
        roleResponseDto.setMessage("Role Created SuccessFully !! ");
        roleResponseDto.setRole(role.getRoleName());
        roleResponseDto.setRoleId(role1.getRoleId());
        return roleResponseDto;
    }

    public Role getRolefromRoleName(String roleName) {
        return roleRepository.findByroleName(roleName).orElseThrow(() -> new RuntimeException("Role not found: " + roleName));
    }


}
