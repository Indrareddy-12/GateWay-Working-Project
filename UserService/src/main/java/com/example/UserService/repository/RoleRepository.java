package com.example.UserService.repository;

import com.example.UserService.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository  extends JpaRepository<Role,Integer> {

    Optional<Role> findByRole(String role);
}
