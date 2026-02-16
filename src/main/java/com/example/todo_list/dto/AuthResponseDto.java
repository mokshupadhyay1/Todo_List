package com.example.todo_list.dto;

public record AuthResponseDto(

        String token,

        String userId,

        String message

) {
}
