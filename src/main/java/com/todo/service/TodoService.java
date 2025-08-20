package com.todo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.todo.Repository.TodoRepo;
import com.todo.model.Todo;
@Service
public class TodoService {
    @Autowired
    TodoRepo repo;

    public List<Todo> getAllTodoItems() {
        List<Todo> todoList = new ArrayList<>();
        repo.findAll().forEach(todoList::add);
        return todoList;
    }

    public Todo getTodoItemById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Boolean updateStatus(Long id) {
        Optional<Todo> optionalTodo = repo.findById(id);
        if (optionalTodo.isPresent()) {
            Todo todo = optionalTodo.get();
            todo.setStatus("completed");
            repo.save(todo);
            return true;
        }
        return false;
    }

    public Boolean saveOrUpdateTodoItem(Todo todo) {
        Todo updatedObj = repo.save(todo);
        return getTodoItemById(updatedObj.getId()) != null;
    }

    public Boolean deleteTodoItem(Long id) {
        Optional<Todo> optionalTodo = repo.findById(id);
        if (optionalTodo.isPresent()) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
