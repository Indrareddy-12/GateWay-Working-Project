package com.example.auth_service.repository;

import com.example.auth_service.entity.SecUsers;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SecUserRepository extends JpaRepository<SecUsers,Long> {
    Optional<SecUsers> findByUsername(String username);
}
