package com.example.UserService.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Table(name = "UserAccount")
@Data
@Entity
public class UserAccount {

    @Id
    @SequenceGenerator(name = "", sequenceName = "Acc_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "Acc_seq")
    private Integer id;
    @Column(unique = true)
    private String name;
    private String accountType;
    private long accountNumber;
    private double currentBalance;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "userRoles_11",
            joinColumns = @JoinColumn(name = "id"),
            inverseJoinColumns = @JoinColumn(name = "roleId")
    )
    private Set<Role> roleSet=new HashSet<>();
    @JsonIgnore
    private String password;
}
