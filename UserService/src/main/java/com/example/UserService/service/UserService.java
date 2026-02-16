package com.example.UserService.service;

import com.example.UserService.dto.*;
import com.example.UserService.integration.SecurityFeignClient;
import com.example.UserService.model.UserAccount;
import com.example.UserService.repository.UserAccountRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserAccountRepository userAccountRepository;
    private final ModelMapper modelMapper;
    private final SecurityFeignClient securityFeignClient;
    private PasswordEncoder passwordEncoder;

    //Registering user in Bank
    public UserCreatedResponseDto userRegister(UserRegisterRequestDto dto) {
        //generating account Numbers
        long AccountNumber = ThreadLocalRandom.current()
                .nextInt(10000000, 100000000);
        UserAccount user = modelMapper.map(dto, UserAccount.class);
        user.setAccountNumber(AccountNumber);
        user.setCurrentBalance(dto.getInitialDeposit());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        userAccountRepository.save(user);
        Set<String> roles = new HashSet<>();
        roles.add("ROLE_ADMIN");
        securityFeignClient.createUsers(new UserRegisterDto(dto.getName(), dto.getPassword(), roles));
        log.info("User {} Saved in DB with Account Number : {} ", dto.getName(), user.getAccountNumber());
        return new UserCreatedResponseDto(user.getName(), user.getAccountNumber(), user.getCurrentBalance());
    }

    public LoginResponseDto userLogin(LoginRequestDto loginRequestDto) {
        log.info("sending api request through service using feign");
        LoginResponseDto login = securityFeignClient.login(loginRequestDto);
        System.out.println(login);
        return new LoginResponseDto(login.getActiveToken(),login.getRefreshToken());
    }

    public List<UserAccount> getAllUsers(){
        log.info("Fetching All users from DB");
        return userAccountRepository.findAll();
    }


}
