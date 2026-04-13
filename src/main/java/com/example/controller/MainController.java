package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

//@RestController
@CrossOrigin
public class MainController {
    public static void main(String[] args) {

    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

}
