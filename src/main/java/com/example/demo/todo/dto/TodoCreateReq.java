package com.example.demo.todo.dto;

import jakarta.validation.constraints.NotBlank;

public class TodoCreateReq {

    @NotBlank(message = "Başlık kısmı boş bırakılamaz")
    private  String title;

    private String owner;

    public String getTitle(){
        return  this.title;
    }

    public String getOwner() { return this.owner;}

    public void setTitle(String title){
        this.title = title;
    }

    public void setOwner(String owner){this.owner = owner;}






}
