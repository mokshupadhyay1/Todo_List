package com.example.todo_list.dto;

import lombok.Data;

@Data
public class TodoRequestDto {

    private String title;

    private String description;

    private String dueDate;

    private boolean status;

}
