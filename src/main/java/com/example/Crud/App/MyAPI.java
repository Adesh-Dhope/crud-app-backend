package com.example.Crud.App;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyAPI {

    @GetMapping("/abc")
    public String MyHello() {
        return "Hello, this is my first api program";
    }

}
