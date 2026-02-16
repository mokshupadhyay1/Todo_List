package com.example.todo_list.repository;

import com.example.todo_list.model.TodoModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface TodoRepository
        extends MongoRepository<TodoModel, String> {

    List<TodoModel> findByUserId(String userId);

}
