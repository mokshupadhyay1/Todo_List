package com.example.todo_list.service;

import com.example.todo_list.dto.AuthResponseDto;
import com.example.todo_list.dto.LoginRequestDto;
import com.example.todo_list.dto.RegisterRequestDto;
import com.example.todo_list.model.UserModel;
import com.example.todo_list.repository.UserRepository;
import com.example.todo_list.utils.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;



    // REGISTER
    public AuthResponseDto register(RegisterRequestDto dto) {

        UserModel existingUser =
                userRepository.findByEmail(dto.getEmail());

        if (existingUser != null) {

            return new AuthResponseDto(

                    null,
                    null,
                    "User already exists"

            );
        }


        UserModel user = new UserModel();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());

        // ⚠ IMPORTANT: save and store returned object
        UserModel savedUser =
                userRepository.save(user);


        // now id guaranteed present
        String token =
                jwtUtil.generateToken(savedUser.getId());


        return new AuthResponseDto(

                token,
                savedUser.getId(),
                "User Registered Successfully"

        );

    }



    // LOGIN
    public AuthResponseDto login(LoginRequestDto dto) {

        UserModel user =
                userRepository.findByEmail(dto.getEmail());

        if (user == null) {

            return new AuthResponseDto(

                    null,
                    null,
                    "User not found"

            );
        }


        if (!user.getPassword()
                .equals(dto.getPassword())) {

            return new AuthResponseDto(

                    null,
                    null,
                    "Invalid password"

            );
        }



        String token =
                jwtUtil.generateToken(user.getId());


        return new AuthResponseDto(

                token,
                user.getId(),
                "Login Successful"

        );

    }

}
