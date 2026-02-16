package com.example.auth_service.service;

import com.example.auth_service.dto.LoginRequestDto;
import com.example.auth_service.dto.LoginResponseDto;
import com.example.auth_service.dto.UserRegisterDto;
import com.example.auth_service.entity.SecUsers;
import com.example.auth_service.exception.RoleNotFoundException;
import com.example.auth_service.repository.SecRoleRepository;
import com.example.auth_service.repository.SecUserRepository;
import com.example.auth_service.security.CustomUserDetailService;
import com.example.auth_service.security.JwtUtil;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Slf4j
@Service
@AllArgsConstructor
public class AuthService {
    private final SecUserRepository secUserRepository;
    private final SecRoleRepository secRoleRepository;
    private final CustomUserDetailService customUserDetailService;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

    public SecUsers registerUser(UserRegisterDto dto){
        SecUsers user=new SecUsers();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRoles(dto.getRoles().stream().map(roles-> secRoleRepository.findByRoleName(roles).orElseThrow(
                ()-> new RoleNotFoundException("Role with name: "+roles+" not found!")
        )).collect(Collectors.toSet()));
        return secUserRepository.save(user);
    }

        public LoginResponseDto login(LoginRequestDto dto){
        LoginResponseDto loginResponseDto=new LoginResponseDto();
            Authentication authenticate = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(dto.getUsername(),dto.getPassword())
            );
            UserDetails userDetails = (UserDetails) authenticate.getPrincipal();
         loginResponseDto.setActiveToken(jwtUtil.generateActiveToken(userDetails));
         loginResponseDto.setRefreshToken(jwtUtil.generateRefreshToken(userDetails));
         log.info("login....");
         return loginResponseDto;
        }


        public String generateActiveToken(String refreshToken){
            String username = jwtUtil.extractUsername(refreshToken);
            UserDetails userDetails = customUserDetailService.loadUserByUsername(username);
            return jwtUtil.generateActiveToken(userDetails);
        }



    public LoginResponseDto handleLogin(LoginRequestDto dto){
        String username = dto.getUsername();
        UserDetails userDetails = customUserDetailService.loadUserByUsername(username);
        String active = jwtUtil.generateActiveToken(userDetails);
        String refresh = jwtUtil.generateRefreshToken(userDetails);
        return new LoginResponseDto(active,refresh);

    }

}
