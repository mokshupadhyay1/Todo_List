package com.example.todo_list.controller;

import com.example.todo_list.dto.AuthResponseDto;
import com.example.todo_list.dto.LoginRequestDto;
import com.example.todo_list.dto.RegisterRequestDto;
import com.example.todo_list.service.AuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {


    @Autowired
    private AuthService authService;



    @PostMapping("/register")
    public AuthResponseDto register(

            @RequestBody RegisterRequestDto dto){

        return authService.register(dto);

    }



    @PostMapping("/login")
    public AuthResponseDto login(

            @RequestBody LoginRequestDto dto){

        return authService.login(dto);

    }

}
