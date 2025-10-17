package com.example.demo.todo.dto;

import com.example.demo.todo.Todo;

public class TodoMapper {

    public static TodoResp todoResp(Todo t){
        return new TodoResp(
                t.getId(),
                t.getTitle(),
                t.isDone(),
                t.getCreatedAt(),
                t.getOwner()
        );

    }


}
