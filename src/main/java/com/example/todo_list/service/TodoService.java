package com.example.todo_list.service;

import com.example.todo_list.dto.TodoRequestDto;
import com.example.todo_list.model.TodoModel;
import com.example.todo_list.repository.TodoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    @Autowired
    private TodoRepository todoRepository;



    // CREATE TODO
    public TodoModel createTodo(TodoRequestDto dto, String userId){

        TodoModel todo = new TodoModel();

        todo.setTitle(dto.getTitle());
        todo.setDescription(dto.getDescription());
        todo.setDueDate(dto.getDueDate());
        todo.setStatus(false);
        todo.setUserId(userId);

        return todoRepository.save(todo);

    }



    // GET ALL TODOS
    public List<TodoModel> getAllTodos(String userId){

        return todoRepository.findByUserId(userId);

    }



    // GET SINGLE TODO
    public TodoModel getTodoById(String id){

        return todoRepository.findById(id).orElse(null);

    }



    // UPDATE TODO
    public TodoModel updateTodo(String id, TodoRequestDto dto){

        TodoModel todo =
                todoRepository.findById(id).orElse(null);

        if(todo != null){

            todo.setTitle(dto.getTitle());
            todo.setDescription(dto.getDescription());
            todo.setDueDate(dto.getDueDate());
            todo.setStatus(dto.isStatus());

            return todoRepository.save(todo);
        }

        return null;
    }



    // DELETE TODO
    public String deleteTodo(String id){

        todoRepository.deleteById(id);

        return "Todo Deleted Successfully";
    }

}
