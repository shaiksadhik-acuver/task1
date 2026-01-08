package com.sadhik.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sadhik.demo.dto.UserDto;
import com.sadhik.demo.servcice.UserService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class HelloController {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String greet() {
        return "Hello world";
    }

    @PostMapping("/user")
    public String createUser(@RequestBody UserDto user) {

        return userService.createUser(user);
    }

}
