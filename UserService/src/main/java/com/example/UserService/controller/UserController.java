package com.example.UserService.controller;

import com.example.UserService.dto.LoginRequestDto;
import com.example.UserService.dto.LoginResponseDto;
import com.example.UserService.dto.UserCreatedResponseDto;
import com.example.UserService.dto.UserRegisterRequestDto;
import com.example.UserService.model.UserAccount;
import com.example.UserService.service.UserService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/bank")
public class UserController {

    private final UserService userService;

    @PostMapping("/registerUser")
    public ResponseEntity<UserCreatedResponseDto> registerUser(@RequestBody @Validated UserRegisterRequestDto dto) {
        return new ResponseEntity<>(userService.userRegister(dto), HttpStatus.OK);
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> userLogin(@RequestBody LoginRequestDto dto){

        log.info("Controller of userService");
        return new ResponseEntity<>(userService.userLogin(dto),HttpStatus.OK);
    }
    @GetMapping("/getAllUsers")
    public ResponseEntity<List<UserAccount>> fetchAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }
}
