package com.example.UserService.integration;

import com.example.UserService.dto.LoginRequestDto;
import com.example.UserService.dto.LoginResponseDto;
import com.example.UserService.dto.SecUsers;
import com.example.UserService.dto.UserRegisterDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "auth-service")
public interface SecurityFeignClient {

    @PostMapping("auth/create")
    public ResponseEntity<SecUsers> createUsers(@RequestBody UserRegisterDto dto);

    @PostMapping("auth/login")
    public LoginResponseDto login(@RequestBody LoginRequestDto dto);


}
