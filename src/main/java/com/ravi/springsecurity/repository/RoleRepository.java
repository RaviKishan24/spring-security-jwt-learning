package com.ravi.springsecurity.repository;

import com.ravi.springsecurity.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Long> {

    Optional<Role> findByroleName(String rolename);
}
