package com.example.UserService;

import com.example.UserService.dto.UserCreatedResponseDto;
import com.example.UserService.model.UserAccount;
import com.example.UserService.repository.UserAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

import java.util.List;
import java.util.stream.Collectors;

@SpringBootApplication
@EnableFeignClients
@EnableDiscoveryClient
public class UserServiceApplication implements CommandLineRunner {

    @Autowired
    private UserAccountRepository repository;

    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);

    }

    @Override
    public void run(String... args) throws Exception {

        UserCreatedResponseDto dto = new
                UserCreatedResponseDto("Indra", 4444, 423.4);
        UserCreatedResponseDto dto2 = new
                UserCreatedResponseDto("Rahul", 555, 433.4);

        List<UserAccount> all = repository.findAll();
        String savings = all.stream()
                .filter(userAccount -> userAccount.getAccountType().
                        equalsIgnoreCase("savings"))
                .map(UserAccount::getName)
                .collect(Collectors.joining(","));
        System.out.println(savings);
    }
}
