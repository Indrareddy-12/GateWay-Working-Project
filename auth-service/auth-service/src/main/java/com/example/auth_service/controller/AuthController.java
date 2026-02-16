package com.example.auth_service.controller;

import com.example.auth_service.dto.LoginRequestDto;
import com.example.auth_service.dto.LoginResponseDto;
import com.example.auth_service.dto.UserRegisterDto;
import com.example.auth_service.entity.SecUsers;
import com.example.auth_service.security.JwtUtil;
import com.example.auth_service.service.AuthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService service;

    public AuthController(AuthService service, JwtUtil jwtUtil) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<SecUsers> createUsers(@RequestBody UserRegisterDto dto){
        log.info("User {} is created",dto.getUsername());
        return new ResponseEntity<>(service.registerUser(dto), HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto dto){
        log.info("Request hit AuthController {} {}",dto.getUsername(),dto.getPassword());
        return ResponseEntity.ok(service.handleLogin(dto));
    }

    @GetMapping("/activeToken")
    public ResponseEntity<String> generateActiveToken(@RequestParam String refreshToken){
        return new ResponseEntity<>(service.generateActiveToken(refreshToken),HttpStatus.OK);
    }

}

