package com.learning.ToDo;

import com.learning.ToDo.models.ToDo;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RequestMapping("/api/v1")
@Slf4j
@ApiResponses(value = {
        @ApiResponse(responseCode = "200",description = "Operation Successful"),
        @ApiResponse(responseCode = "404",description = "Operation Failed")
})
public class ToDoController {
    @GetMapping("/")
    String hello(){
        return "Hello World!";
    }

    @Autowired
    private ToDoService todoService;
    @PostMapping("/create")
    ResponseEntity<ToDo> createTodo(@RequestBody ToDo body){
        return new ResponseEntity<>(todoService.createTodo(body), HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    ResponseEntity<ToDo> getTodo(@PathVariable long id){
        try{
            ToDo createdTodo = todoService.getTodo(id);
            return new ResponseEntity<>(createdTodo, HttpStatus.OK);
        }
        catch (RuntimeException exception){
            ToDo ToDo = null;
            log.info("Item not found");
//            log.warn("Item not found");
//            log.error("Item not found");
            return new ResponseEntity<>(ToDo, HttpStatus.NOT_FOUND);
        }
//        return new ResponseEntity<>(todoService.getTodo(id), HttpStatus.OK);
    }

    @GetMapping("/all")
    ResponseEntity<List<ToDo>> getAll(){
        return new ResponseEntity<>(todoService.getAll(),HttpStatus.OK);
    }

    @PutMapping("/update")
    ResponseEntity<ToDo> updateTodo(@RequestBody ToDo todo){
        return new ResponseEntity<>(todoService.updateTodo(todo),HttpStatus.OK);
    }



    @DeleteMapping("/delete")
    void deleteTodo(@RequestBody ToDo todo){
        todoService.deleteTodo(todo);
    }

    @DeleteMapping("/did/{id}")
    void deleteTodo(@PathVariable long id){
        todoService.deleteById(id);
    }
    @DeleteMapping("/del")
    ResponseEntity<String> deleteAll(){
        todoService.deleteAll();
        return ResponseEntity.ok("All items have been successfully deleted.");
    }

    @GetMapping("/ac")
    ResponseEntity<List<ToDo>> getCompleted(){
        return new ResponseEntity<>(todoService.getCompleted(),HttpStatus.OK);
    }

    @GetMapping("/anc")
    ResponseEntity<List<ToDo>> getInCompleted(){
        return new ResponseEntity<>(todoService.getInCompleted(),HttpStatus.OK);
    }

    @GetMapping("/page")
    ResponseEntity<Page<ToDo>> getTodoByPage(@RequestParam int page, @RequestParam int size){
        return new ResponseEntity<>(todoService.getPagedTodos(page,size),HttpStatus.OK);
    }

}
