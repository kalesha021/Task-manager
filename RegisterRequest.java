package com.minijira.taskmanager.dto;

import lombok.Data;

@Data
public class RegisterRequest {

    private String name;
    private String email;
    private String password;
}

//encapsulation with private access modifier....