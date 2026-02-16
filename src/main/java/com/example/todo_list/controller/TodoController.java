package com.example.todo_list.controller;

import com.example.todo_list.dto.TodoRequestDto;
import com.example.todo_list.model.TodoModel;
import com.example.todo_list.service.TodoService;
import com.example.todo_list.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
public class TodoController {


    @Autowired
    private TodoService todoService;


    @Autowired
    private JwtUtil jwtUtil;



    // ✅ CREATE TODO (UPDATED SAFE VERSION)
    @PostMapping("/create")
    public TodoModel createTodo(

            @RequestHeader("Authorization") String authHeader,
            @RequestBody TodoRequestDto dto){

        if(authHeader == null || !authHeader.startsWith("Bearer ")){

            throw new RuntimeException("Invalid Authorization header");

        }

        String token = authHeader.substring(7).trim();

        String userId =
                jwtUtil.extractUserId(token);

        return todoService.createTodo(dto, userId);

    }



    // ✅ GET ALL TODOS (UPDATED SAFE VERSION)
    @GetMapping("/getAll")
    public List<TodoModel> getAllTodos(

            @RequestHeader("Authorization") String authHeader){

        if(authHeader == null || !authHeader.startsWith("Bearer ")){

            throw new RuntimeException("Invalid Authorization header");

        }

        String token = authHeader.substring(7).trim();

        String userId =
                jwtUtil.extractUserId(token);

        return todoService.getAllTodos(userId);

    }



    // GET SINGLE TODO
    @GetMapping("/get/{id}")
    public TodoModel getTodoById(

            @PathVariable String id){

        return todoService.getTodoById(id);

    }



    // UPDATE TODO
    @PutMapping("/update/{id}")
    public TodoModel updateTodo(

            @PathVariable String id,
            @RequestBody TodoRequestDto dto){

        return todoService.updateTodo(id, dto);

    }



    // DELETE TODO
    @DeleteMapping("/delete/{id}")
    public String deleteTodo(

            @PathVariable String id){

        return todoService.deleteTodo(id);

    }

}
