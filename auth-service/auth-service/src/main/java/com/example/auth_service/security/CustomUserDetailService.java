package com.example.auth_service.security;

import com.example.auth_service.entity.SecUsers;
import com.example.auth_service.exception.UserNotFoundException;
import com.example.auth_service.repository.SecUserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class CustomUserDetailService implements UserDetailsService {
    private final SecUserRepository secUserRepository;

    public CustomUserDetailService(SecUserRepository secUserRepository) {
        this.secUserRepository = secUserRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SecUsers user = secUserRepository.findByUsername(username).orElseThrow(() ->
                new UserNotFoundException("User not found with name: " + username));

        Set<SimpleGrantedAuthority> authorities = user.getRoles().stream().map(roles -> new SimpleGrantedAuthority(roles.getRoleName()))
                .collect(Collectors.toSet());
        return new User(user.getUsername(),user.getPassword(),authorities);

    }
}
