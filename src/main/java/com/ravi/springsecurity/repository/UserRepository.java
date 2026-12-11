package com.ravi.springsecurity.repository;

import com.ravi.springsecurity.entity.User;
import jakarta.persistence.Entity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    @EntityGraph(attributePaths = "userRole")
    Optional<User> findByUserName(String UserId);
}






