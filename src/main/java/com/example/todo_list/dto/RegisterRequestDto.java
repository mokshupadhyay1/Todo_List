package com.example.todo_list.dto;

import lombok.Data;

@Data
public class RegisterRequestDto {

    private String name;

    private String email;

    private String password;
}
