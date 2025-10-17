package com.example.demo.todo.dto;

import java.time.LocalDateTime;

public class TodoResp {

    private Long id;
    private String title;
    private String owner;
    private boolean done;
    private LocalDateTime createdAt;

    public TodoResp (Long id,String title,Boolean done,LocalDateTime createdAt,String owner){
        this.id        = id;
        this.title     = title;
        this.done      = done;
        this.createdAt = createdAt;
        this.owner = owner;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public boolean isDone() { return done; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public String getOwner(){return  owner;}





}
