package com.example.demo.todo.dto;

import jakarta.validation.constraints.NotBlank;

public class TodoUpdateReq {

    @NotBlank(message = "Başlık kısmı boş bırakılamaz")
    private String title;

    private Boolean done;

    public String getTitle(){
       return this.title;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public Boolean getDone(){
        return this.done;
    }

    public void setDone(Boolean done){
        this.done = done;
    }






}
