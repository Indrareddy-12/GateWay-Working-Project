package com.example.auth_service.service;


import com.example.auth_service.entity.SecUsers;
import com.example.auth_service.repository.SecUserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AdminService {
    private final SecUserRepository secUserRepository;

    public List<SecUsers> getAllUsers(){
        return secUserRepository.findAll();
    }
}
