package com.example.todo_list.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "todos")
public class TodoModel {

    @Id
    private String id;

    private String title;

    private String description;

    private String dueDate;

    private boolean status;

    private String userId;

}
