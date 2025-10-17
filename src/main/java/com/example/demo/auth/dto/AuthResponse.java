package com.example.demo.auth.dto;
import java.util.Set;

public class AuthResponse {

    private String username;
    private String token;
    private Set<String> roles;

    public AuthResponse(String username,String token,Set<String> roles){
        this.username = username;
        this.token = token;
        this.roles = roles;
    }

    public String getToken() { return token; }
    public String getUsername() { return username; }
    public Set<String> getRoles() { return roles; }






}
