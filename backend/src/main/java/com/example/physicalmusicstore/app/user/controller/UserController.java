package com.example.physicalmusicstore.app.user.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.physicalmusicstore.app.user.dto.UserResponse;
import com.example.physicalmusicstore.app.user.dto.UsersResponse;
import com.example.physicalmusicstore.app.user.facade.UserFacade;


@RestController
@RequestMapping("/api")
public class UserController {
    private final UserFacade userFacade;

    public UserController(UserFacade userFacade) {{
        this.userFacade = userFacade;
    }}

    @GetMapping("/users")
    public UsersResponse getAll() {
        return this.userFacade.getAll();
    }

    @GetMapping("/user/{id}")
    public UserResponse getById(@PathVariable Long id) {
        return this.userFacade.getOneById(id);
    }
}