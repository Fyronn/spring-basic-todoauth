package com.example.demo.auth.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequest {

    @NotBlank @Size(min = 3,max = 15)
    private  String username;

    @NotBlank @Size(min=5,max = 130)
    private String password;


    public String getUsername(){
        return this.username;
    }

    private void setUsername(String username) {this.username = username;}

    public String getPassword(){return password;}

    private void setPassword(String password){this.password=password;}









}
