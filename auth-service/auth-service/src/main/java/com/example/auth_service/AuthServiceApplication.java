package com.example.auth_service;

import com.example.auth_service.entity.SecUsers;
import com.example.auth_service.repository.SecRoleRepository;
import com.example.auth_service.repository.SecUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

import java.util.List;

@SpringBootApplication
@EnableFeignClients
public class AuthServiceApplication  implements CommandLineRunner {

    @Autowired
    private  SecRoleRepository roleRepository;
    @Autowired
    private SecUserRepository userRepository;

	public static void main(String[] args) {
		SpringApplication.run(AuthServiceApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        List<SecUsers> all = userRepository.findAll();
        System.out.println(all);
    }
}
