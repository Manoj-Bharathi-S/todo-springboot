package com.learning.ToDo;

import com.learning.ToDo.models.ToDo;
import com.learning.ToDo.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ToDoService {
    @Autowired
    private TodoRepository todoRepository;


    public ToDo createTodo(ToDo todo){
        return todoRepository.save(todo);
    }

    public ToDo getTodo(Long id){
        return todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found"));
    }

    public List<ToDo> getAll() {
        return todoRepository.findAll();
    }

    public ToDo updateTodo(ToDo todo) {
            return todoRepository.save(todo);

    }

    public void deleteTodo(ToDo todo) {
        todoRepository.delete(todo);
    }

    public void deleteById(Long id) {
        todoRepository.deleteById(id);
    }

    public void deleteAll() {
        todoRepository.deleteAll();
    }

    public List<ToDo> getCompleted() {
        return todoRepository.findAllCompleteTodos();
    }
    public List<ToDo> getInCompleted() {
        return todoRepository.findAllInCompleteTodos();
    }


    public Page<ToDo> getPagedTodos(int page, int size){
        Pageable pageable = PageRequest.of(page,size);
        return todoRepository.findAll(pageable);
    }


}
