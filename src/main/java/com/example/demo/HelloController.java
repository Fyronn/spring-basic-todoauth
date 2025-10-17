package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // /hello?name=Furkan -> "Merhaba Furkan"
    @GetMapping("/hello")
    public String helloQuery(
            @RequestParam(name = "name", required = false, defaultValue = "Dünya")
            String name
    ) {
        return "Merhaba " + name;
    }

    // /hello/Furkan -> "Merhaba Furkan"
    @GetMapping("/hello/{name}")
    public String helloPath(@PathVariable String name) {
        return "Merhaba " + name;
    }
}
