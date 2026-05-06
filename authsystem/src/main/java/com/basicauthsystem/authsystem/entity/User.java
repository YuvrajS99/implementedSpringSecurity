package com.basicauthsystem.authsystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    private  String username;

    private  String password;

    @Column(unique = true)
    private  String email;

    @Enumerated(EnumType.STRING)
    private  Role role;

}
