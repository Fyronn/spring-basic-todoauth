package com.example.demo.todo;

import com.example.demo.todo.dto.TodoCreateReq;
import com.example.demo.todo.dto.TodoResp;
import com.example.demo.todo.dto.TodoUpdateReq;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    @GetMapping
    public List<TodoResp> getList(){
        return service.list();

    }

    @GetMapping("/{id}")
    public TodoResp getTodo(@PathVariable Long id){
        return service.get(id);

    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TodoResp create(@RequestBody @Valid TodoCreateReq req){
        return service.create(req);
    }


    @PutMapping("/{id}")
    public TodoResp update ( @PathVariable Long id , @RequestBody @Valid TodoUpdateReq t ){
        return service.update(id, t);

    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete (@PathVariable Long id){
        service.delete(id);
    }









}
